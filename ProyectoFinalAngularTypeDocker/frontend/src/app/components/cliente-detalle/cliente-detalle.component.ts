import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { ClienteService } from '../../shared/services/cliente.service';
import { Cliente } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-cliente-detalle',
  imports: [RouterLink],
  templateUrl: './cliente-detalle.component.html',
  styleUrl: './cliente-detalle.component.css'
})
export class ClienteDetalleComponent implements OnInit {
  private ruta = inject(ActivatedRoute);
  private clienteService = inject(ClienteService);
  private notificacion = inject(MatSnackBar);

  cliente = signal<Cliente | null>(null);
  resumen = signal<any>(null);
  confirmDialogOpen = signal(false);

  puntosCanjeables = computed(() => (this.cliente()?.puntos ?? 0) >= 3000);
  montoEstimado = computed(() => (this.cliente()?.puntos ?? 0) * 5);

  ngOnInit(): void {
    this.ruta.params.subscribe(params => {
      this.cargarDatos(params['id']);
    });
  }

  cargarDatos(id: string): void {
    this.clienteService.getById(id).subscribe(cliente => this.cliente.set(cliente));
    this.clienteService.getResumen(id).subscribe(resumen => this.resumen.set(resumen));
  }

  canjearPuntos(): void {
    const id = this.ruta.snapshot.params['id'];
    this.clienteService.canjearPuntos(id).subscribe({
      next: (resultado) => {
        this.notificacion.open(`¡Canje exitoso! Monto recibido: ₡${resultado.monto_recibido?.toLocaleString()}`, 'Cerrar', { duration: 4000 });
        this.cargarDatos(id);
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al canjear puntos', 'Cerrar', { duration: 3000 });
      }
    });
    this.confirmDialogOpen.set(false);
  }

  formatDate(fecha: Date | string): string {
    if (!fecha) return '';
    return new Date(fecha).toLocaleDateString('es-CR');
  }
}
