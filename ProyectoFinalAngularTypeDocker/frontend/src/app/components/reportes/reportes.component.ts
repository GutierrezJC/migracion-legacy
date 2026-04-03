import { Component, signal, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ClienteService } from '../../shared/services/cliente.service';
import { CreditoService } from '../../shared/services/credito.service';
import { Cliente } from '../../shared/models/models';

@Component({
  selector: 'app-reportes',
  imports: [FormsModule],
  templateUrl: './reportes.component.html',
  styleUrl: './reportes.component.css'
})
export class ReportesComponent implements OnInit {
  private clienteService = inject(ClienteService);
  private creditoService = inject(CreditoService);

  clientes = signal<Cliente[]>([]);
  clienteSeleccionadoId = '';
  fechaConsulta = new Date().toISOString().split('T')[0];
  resultado = signal<any>(null);

  ngOnInit(): void {
    this.clienteService.getAll().subscribe(clientes => this.clientes.set(clientes));
  }

  consultarSaldo(): void {
    if (!this.clienteSeleccionadoId) return;
    this.clienteService.getResumen(this.clienteSeleccionadoId).subscribe(resumen => {
      this.resultado.set({ tipo: 'saldo', cliente: resumen.cliente, creditoActivo: resumen.credito_activo, fecha: this.fechaConsulta });
    });
  }

  consultarPuntos(): void {
    if (!this.clienteSeleccionadoId) return;
    this.clienteService.getResumen(this.clienteSeleccionadoId).subscribe(resumen => {
      this.resultado.set({ tipo: 'puntos', cliente: resumen.cliente, canjes: resumen.historial_canjes, fecha: this.fechaConsulta });
    });
  }

  calcularIntereses(): void {
    if (!this.clienteSeleccionadoId) return;
    this.clienteService.getCreditoActivo(this.clienteSeleccionadoId).subscribe(creditoActivo => {
      if (creditoActivo?.id) {
        this.creditoService.calcularIntereses(creditoActivo.id).subscribe(({ intereses }) => {
          this.resultado.set({ tipo: 'intereses', creditoActivo, interesesCalculados: intereses, fecha: this.fechaConsulta });
        });
      }
    });
  }

  generarFactura(): void {
    if (!this.clienteSeleccionadoId) return;
    this.clienteService.getHistorialCompras(this.clienteSeleccionadoId).subscribe(ventas => {
      const ultimaVenta = ventas[ventas.length - 1];
      this.resultado.set({ tipo: 'factura', venta: ultimaVenta, fecha: this.fechaConsulta });
    });
  }

  formatDate(fechaStr: string, opts?: Intl.DateTimeFormatOptions): string {
    const opcionesPredeterminadas: Intl.DateTimeFormatOptions = { day: 'numeric', month: 'long', year: 'numeric' };
    return new Date(fechaStr).toLocaleDateString('es-CR', opts ?? opcionesPredeterminadas);
  }
}
