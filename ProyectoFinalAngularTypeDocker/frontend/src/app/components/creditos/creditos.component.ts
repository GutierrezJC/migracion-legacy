import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CreditoService } from '../../shared/services/credito.service';
import { ClienteService } from '../../shared/services/cliente.service';
import { Credito, Cliente } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-creditos',
  imports: [RouterLink],
  templateUrl: './creditos.component.html',
  styleUrl: './creditos.component.css'
})
export class CreditosComponent implements OnInit {
  private creditoService = inject(CreditoService);
  private clienteService = inject(ClienteService);
  private notificacion = inject(MatSnackBar);

  creditos = signal<Credito[]>([]);
  clientes = signal<Cliente[]>([]);
  creditosMorosos = signal<Credito[]>([]);
  interesesMora = signal<Record<string, number>>({});
  pestanaActiva = signal<'activos' | 'cancelados' | 'todos'>('activos');

  creditosActivos = computed(() => this.creditos().filter(c => c.estado === 'activo'));
  creditosCancelados = computed(() => this.creditos().filter(c => c.estado === 'cancelado'));
  totalPorCobrar = computed(() => this.creditosActivos().reduce((sum, c) => sum + c.saldo_pendiente, 0));
  totalPorCobrarK = computed(() => Math.round(this.totalPorCobrar() / 1000));

  ngOnInit(): void {
    this.cargarDatos();
  }

  cargarDatos(): void {
    this.creditoService.getAll().subscribe(c => this.creditos.set(c));
    this.clienteService.getAll().subscribe(c => this.clientes.set(c));
    this.creditoService.getMora().subscribe(morosos => {
      this.creditosMorosos.set(morosos);
      const map: Record<string, number> = {};
      morosos.forEach(m => {
        this.creditoService.calcularIntereses(m.id).subscribe(({ intereses }) => {
          map[m.id] = intereses;
          this.interesesMora.set({ ...map });
        });
      });
    });
  }

  obtenerNombreCliente(clienteId: string): string {
    const c = this.clientes().find(cl => cl.id === clienteId);
    return c ? `${c.nombre} ${c.apellidos}` : 'N/A';
  }

  calcularInteresesCredito(creditoId: string): number {
    return this.interesesMora()[creditoId] ?? 0;
  }

  aplicarIntereses(creditoId: string): void {
    this.creditoService.aplicarIntereses(creditoId).subscribe({
      next: (resultado) => {
        this.notificacion.open(`Intereses moratorios aplicados: ₡${resultado.intereses_aplicados.toLocaleString()}`, 'Cerrar', { duration: 4000 });
        this.cargarDatos();
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al aplicar intereses', 'Cerrar', { duration: 3000 });
      }
    });
  }

  formatDate(fecha: Date | string): string {
    return new Date(fecha).toLocaleDateString('es-CR');
  }

  obtenerCreditosMostrados(): Credito[] {
    const pestana = this.pestanaActiva();
    if (pestana === 'activos') return this.creditosActivos();
    if (pestana === 'cancelados') return this.creditosCancelados();
    return this.creditos();
  }
}
