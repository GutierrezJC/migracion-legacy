import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { RouterLink } from '@angular/router';
import { DashboardService } from '../../shared/services/dashboard.service';
import { CreditoService } from '../../shared/services/credito.service';
import { Credito } from '../../shared/models/models';

@Component({
  selector: 'app-dashboard',
  imports: [RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {
  private dashboardService = inject(DashboardService);
  private creditoService = inject(CreditoService);

  estadisticas = signal<any>(null);
  creditosMorosos = signal<Credito[]>([]);

  totalPorCobrarK = computed(() => {
    const s = this.estadisticas();
    return s ? Math.round(s.total_por_cobrar / 1000) : 0;
  });

  ngOnInit(): void {
    this.dashboardService.getEstadisticas().subscribe(e => this.estadisticas.set(e));
    this.creditoService.getMora().subscribe(c => this.creditosMorosos.set(c));
  }
}
