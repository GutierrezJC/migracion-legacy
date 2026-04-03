import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ProductoService } from '../../shared/services/producto.service';
import { ProveedorService } from '../../shared/services/proveedor.service';
import { Producto, Proveedor } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

const CATEGORIAS = ['Línea blanca', 'Colchonería', 'Artículos deportivos'];

@Component({
  selector: 'app-productos',
  imports: [FormsModule],
  templateUrl: './productos.component.html',
  styleUrl: './productos.component.css'
})
export class ProductosComponent implements OnInit {
  private productoService = inject(ProductoService);
  private proveedorService = inject(ProveedorService);
  private notificacion = inject(MatSnackBar);

  productos = signal<Producto[]>([]);
  proveedores = signal<Proveedor[]>([]);
  terminoBusqueda = signal('');
  filtroCategoria = signal('all');
  dialogoAbierto = signal(false);
  datosFormulario: Partial<Producto> = {};

  readonly categorias = CATEGORIAS;

  productosFiltrados = computed(() => {
    const termino = this.terminoBusqueda().toLowerCase();
    const categoria = this.filtroCategoria();
    return this.productos().filter(p => {
      const coincideBusqueda = p.nombre.toLowerCase().includes(termino) || p.codigo.toLowerCase().includes(termino);
      const coincideCategoria = categoria === 'all' || p.categoria === categoria;
      return coincideBusqueda && coincideCategoria;
    });
  });

  ngOnInit(): void {
    this.cargarDatos();
  }

  cargarDatos(): void {
    this.productoService.getAll().subscribe(productos => this.productos.set(productos));
    this.proveedorService.getAll().subscribe(proveedores => this.proveedores.set(proveedores));
  }

  abrirDialogo(): void {
    this.datosFormulario = {};
    this.dialogoAbierto.set(true);
  }

  cerrarDialogo(): void {
    this.dialogoAbierto.set(false);
    this.datosFormulario = {};
  }

  guardarProducto(): void {
    if (!this.datosFormulario.codigo || !this.datosFormulario.nombre || !this.datosFormulario.categoria || !this.datosFormulario.precio || !this.datosFormulario.proveedor_id) {
      this.notificacion.open('Por favor complete los campos obligatorios', 'Cerrar', { duration: 3000 });
      return;
    }

    this.productoService.create({
      codigo: this.datosFormulario.codigo!,
      nombre: this.datosFormulario.nombre!,
      descripcion: this.datosFormulario.descripcion || '',
      categoria: this.datosFormulario.categoria!,
      precio: Number(this.datosFormulario.precio) || 0,
      stock: Number(this.datosFormulario.stock) || 0,
      proveedor_id: this.datosFormulario.proveedor_id!,
    }).subscribe({
      next: () => {
        this.notificacion.open('Producto registrado exitosamente', 'Cerrar', { duration: 3000 });
        this.cerrarDialogo();
        this.cargarDatos();
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al guardar el producto', 'Cerrar', { duration: 3000 });
      }
    });
  }

  obtenerNombreProveedor(proveedorId: string): string {
    return this.proveedores().find(p => p.id === proveedorId)?.nombre || 'N/A';
  }
}
