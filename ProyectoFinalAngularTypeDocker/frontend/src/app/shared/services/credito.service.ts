import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Credito, Abono } from '../models/models';

@Injectable({ providedIn: 'root' })
export class CreditoService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/creditos`;

  getAll(): Observable<Credito[]> {
    return this.http.get<Credito[]>(this.base);
  }

  getById(id: string): Observable<Credito> {
    return this.http.get<Credito>(`${this.base}/${id}`);
  }

  getMora(): Observable<Credito[]> {
    return this.http.get<Credito[]>(`${this.base}/mora`);
  }

  getAbonos(creditoId: string): Observable<Abono[]> {
    return this.http.get<Abono[]>(`${this.base}/${creditoId}/abonos`);
  }

  registrarAbono(creditoId: string, monto: number): Observable<{ success: boolean; nuevo_saldo: number; estado_credito: string }> {
    return this.http.post<any>(`${this.base}/${creditoId}/abonos`, { monto });
  }

  calcularIntereses(creditoId: string): Observable<{ intereses: number }> {
    return this.http.get<{ intereses: number }>(`${this.base}/${creditoId}/intereses`);
  }

  aplicarIntereses(creditoId: string): Observable<{ success: boolean; intereses_aplicados: number }> {
    return this.http.post<any>(`${this.base}/${creditoId}/aplicar-intereses`, {});
  }
}
