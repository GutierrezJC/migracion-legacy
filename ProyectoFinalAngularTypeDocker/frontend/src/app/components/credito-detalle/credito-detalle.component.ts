import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CreditoService } from '../../shared/services/credito.service';
import { ClienteService } from '../../shared/services/cliente.service';
import { VentaService } from '../../shared/services/venta.service';
import { Credito, Cliente, Venta, Abono } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-credito-detalle',
  imports: [RouterLink, FormsModule],
  templateUrl: './credito-detalle.component.html',
  styleUrl: './credito-detalle.component.css'
})
export class CreditoDetalleComponent implements OnInit {
  private ruta = inject(ActivatedRoute);
  private creditoService = inject(CreditoService);
  private clienteService = inject(ClienteService);
  private ventaService = inject(VentaService);
  private notificacion = inject(MatSnackBar);

  credito = signal<Credito | null>(null);
  cliente = signal<Cliente | null>(null);
  venta = signal<Venta | null>(null);
  abonos = signal<Abono[]>([]);
  interesesCalculados = signal<number>(0);
  dialogoAbierto = signal(false);
  montoAbono = '';

  porcentajePagado = computed(() => {
    const c = this.credito();
    if (!c) return 0;
    return ((c.monto_total - c.saldo_pendiente) / c.monto_total) * 100;
  });

  totalAbonado = computed(() => this.abonos().reduce((sum, a) => sum + a.monto, 0));

  cronogramaCuotas = computed(() => {
    const c = this.credito();
    if (!c) return [];
    return Array.from({ length: c.meses_plazo }, (_, i) => {
      const fecha = new Date(c.fecha_inicio);
      fecha.setMonth(fecha.getMonth() + i + 1);
      return { num: i + 1, fecha, isPast: fecha < new Date() };
    });
  });

  ngOnInit(): void {
    this.ruta.params.subscribe(params => this.cargarDatos(params['id']));
  }

  cargarDatos(id: string): void {
    this.creditoService.getById(id).subscribe(creditoData => {
      this.credito.set(creditoData);
      this.clienteService.getById(creditoData.cliente_id).subscribe(c => this.cliente.set(c));
      this.ventaService.getById(creditoData.venta_id).subscribe(v => this.venta.set(v));
      this.creditoService.getAbonos(id).subscribe(a => this.abonos.set(a));
      this.creditoService.calcularIntereses(id).subscribe(({ intereses }) => this.interesesCalculados.set(intereses));
    });
  }

  registrarAbono(): void {
    const id = this.ruta.snapshot.params['id'];
    const monto = parseFloat(this.montoAbono);
    if (isNaN(monto) || monto <= 0) {
      this.notificacion.open('Ingrese un monto válido', 'Cerrar', { duration: 2000 });
      return;
    }
    this.creditoService.registrarAbono(id, monto).subscribe({
      next: () => {
        this.notificacion.open('Abono registrado exitosamente', 'Cerrar', { duration: 3000 });
        this.dialogoAbierto.set(false);
        this.montoAbono = '';
        this.cargarDatos(id);
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al registrar el abono', 'Cerrar', { duration: 3000 });
      }
    });
  }

  fijarCuotaMensual(): void {
    this.montoAbono = this.credito()?.cuota_mensual.toString() ?? '';
  }

  fijarSaldoTotal(): void {
    this.montoAbono = this.credito()?.saldo_pendiente.toString() ?? '';
  }

  formatDate(fechaStr: Date | string, opts?: Intl.DateTimeFormatOptions): string {
    const opcionesPredeterminadas: Intl.DateTimeFormatOptions = { day: 'numeric', month: 'long', year: 'numeric' };
    return new Date(fechaStr).toLocaleDateString('es-CR', opts ?? opcionesPredeterminadas);
  }

  formatDateShort(fecha: Date): string {
    return fecha.toLocaleDateString('es-CR', { month: 'short', year: 'numeric' });
  }
}
