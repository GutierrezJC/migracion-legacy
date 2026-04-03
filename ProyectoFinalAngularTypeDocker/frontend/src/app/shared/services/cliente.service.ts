import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Cliente, ValidacionCredito } from '../models/models';

@Injectable({ providedIn: 'root' })
export class ClienteService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/clientes`;

  getAll(): Observable<Cliente[]> {
    return this.http.get<Cliente[]>(this.base);
  }

  getById(id: string): Observable<Cliente> {
    return this.http.get<Cliente>(`${this.base}/${id}`);
  }

  getByCedula(cedula: string): Observable<Cliente[]> {
    // La API retorna lista filtrada, buscar por cedula en frontend o usar getAll
    return this.http.get<Cliente[]>(this.base);
  }

  create(cliente: Omit<Cliente, 'id' | 'puntos' | 'created_at'>): Observable<Cliente> {
    return this.http.post<Cliente>(this.base, cliente);
  }

  update(id: string, updates: Partial<Cliente>): Observable<Cliente> {
    return this.http.put<Cliente>(`${this.base}/${id}`, updates);
  }

  delete(id: string): Observable<{ deleted: boolean }> {
    return this.http.delete<{ deleted: boolean }>(`${this.base}/${id}`);
  }

  getResumen(id: string): Observable<any> {
    return this.http.get<any>(`${this.base}/${id}/resumen`);
  }

  getHistorialCompras(id: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.base}/${id}/historial-compras`);
  }

  getCreditoActivo(id: string): Observable<any> {
    return this.http.get<any>(`${this.base}/${id}/credito-activo`);
  }

  validarCredito(id: string, monto: number): Observable<ValidacionCredito> {
    return this.http.get<ValidacionCredito>(`${this.base}/${id}/validar-credito`, {
      params: { monto: monto.toString() }
    });
  }

  canjearPuntos(id: string): Observable<{ success: boolean; puntos_canjeados: number; monto_recibido: number; error?: string }> {
    return this.http.post<any>(`${this.base}/${id}/canjear-puntos`, {});
  }
}
