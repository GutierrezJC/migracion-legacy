import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { ClienteService } from '../../shared/services/cliente.service';
import { EmpleadoService } from '../../shared/services/empleado.service';
import { ProductoService } from '../../shared/services/producto.service';
import { VentaService } from '../../shared/services/venta.service';
import { Cliente, Empleado, Producto, VentaItem, CalculoVenta } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-nueva-venta',
  imports: [FormsModule],
  templateUrl: './nueva-venta.component.html',
  styleUrl: './nueva-venta.component.css'
})
export class NuevaVentaComponent implements OnInit {
  private clienteService = inject(ClienteService);
  private empleadoService = inject(EmpleadoService);
  private productoService = inject(ProductoService);
  private ventaService = inject(VentaService);
  private notificacion = inject(MatSnackBar);
  private enrutador = inject(Router);

  clientes = signal<Cliente[]>([]);
  empleados = signal<Empleado[]>([]);
  productos = signal<Producto[]>([]);
  articulosVenta = signal<VentaItem[]>([]);
  calculo = signal<CalculoVenta | null>(null);

  tipoVenta: 'contado' | 'credito' = 'contado';
  clienteId = '';
  empleadoId = '';
  productoSeleccionadoId = '';
  cantidad = 1;

  clienteSeleccionado = computed(() => this.clientes().find(c => c.id === this.clienteId) ?? null);

  cronogramaCuotas = computed(() => {
    const c = this.calculo();
    if (!c || this.tipoVenta !== 'credito') return [];
    return Array.from({ length: 6 }, (_, i) => {
      const fecha = new Date();
      fecha.setMonth(fecha.getMonth() + i + 1);
      return { num: i + 1, cuota: c.cuota_mensual!, fecha };
    });
  });

  ngOnInit(): void {
    this.clienteService.getAll().subscribe(c => this.clientes.set(c));
    this.empleadoService.getAll().subscribe(e => this.empleados.set(e));
    this.productoService.getAll().subscribe(p => this.productos.set(p));
  }

  cambiarTipoVenta(tipo: 'contado' | 'credito'): void {
    this.tipoVenta = tipo;
    this.recalcular();
  }

  private recalcular(): void {
    const articulos = this.articulosVenta();
    if (articulos.length === 0) {
      this.calculo.set(null);
      return;
    }
    this.ventaService.calcular({
      items: articulos.map(i => ({ producto_id: i.producto_id, cantidad: i.cantidad })),
      tipo: this.tipoVenta
    }).subscribe(c => this.calculo.set(c));
  }

  agregarProducto(): void {
    if (!this.productoSeleccionadoId) {
      this.notificacion.open('Seleccione un producto', 'Cerrar', { duration: 2000 });
      return;
    }

    const producto = this.productos().find(p => p.id === this.productoSeleccionadoId);
    if (!producto) return;

    if (this.cantidad > producto.stock) {
      this.notificacion.open('Stock insuficiente', 'Cerrar', { duration: 2000 });
      return;
    }

    const existente = this.articulosVenta().find(i => i.producto_id === this.productoSeleccionadoId);
    if (existente) {
      this.articulosVenta.update(items => items.map(i =>
        i.producto_id === this.productoSeleccionadoId
          ? { ...i, cantidad: i.cantidad + this.cantidad, subtotal: (i.cantidad + this.cantidad) * i.precio_unitario }
          : i
      ));
    } else {
      const nuevoArticulo: VentaItem = {
        producto_id: producto.id,
        producto_nombre: producto.nombre,
        cantidad: this.cantidad,
        precio_unitario: producto.precio,
        subtotal: producto.precio * this.cantidad
      };
      this.articulosVenta.update(items => [...items, nuevoArticulo]);
    }

    this.productoSeleccionadoId = '';
    this.cantidad = 1;
    this.notificacion.open('Producto agregado', 'Cerrar', { duration: 1500 });
    this.recalcular();
  }

  eliminarProducto(productoId: string): void {
    this.articulosVenta.update(items => items.filter(i => i.producto_id !== productoId));
    this.recalcular();
  }

  procesarVenta(): void {
    if (!this.clienteId || !this.empleadoId || this.articulosVenta().length === 0) {
      this.notificacion.open('Complete todos los campos y agregue al menos un producto', 'Cerrar', { duration: 3000 });
      return;
    }

    this.ventaService.registrar({
      cliente_id: this.clienteId,
      empleado_id: this.empleadoId,
      tipo: this.tipoVenta,
      items: this.articulosVenta().map(i => ({ producto_id: i.producto_id, cantidad: i.cantidad }))
    }).subscribe({
      next: (resultado) => {
        this.notificacion.open('Venta registrada exitosamente', 'Cerrar', { duration: 3000 });
        if (this.tipoVenta === 'credito' && resultado.credito) {
          this.enrutador.navigate(['/creditos', resultado.credito.id]);
        } else {
          this.enrutador.navigate(['/clientes', this.clienteId]);
        }
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al registrar la venta', 'Cerrar', { duration: 4000 });
      }
    });
  }

  formatarFechaEtiqueta(fecha: Date): string {
    return fecha.toLocaleDateString('es-CR', { month: 'short', year: 'numeric' });
  }
}
