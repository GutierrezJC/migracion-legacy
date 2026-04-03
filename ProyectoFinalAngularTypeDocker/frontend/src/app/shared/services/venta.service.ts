import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Venta, CalculoVenta } from '../models/models';

interface VentaCreateItem {
  producto_id: string;
  cantidad: number;
}

interface VentaCreate {
  cliente_id: string;
  empleado_id: string;
  tipo: 'contado' | 'credito';
  items: VentaCreateItem[];
}

interface VentaCalcularRequest {
  items: VentaCreateItem[];
  tipo: 'contado' | 'credito';
}

@Injectable({ providedIn: 'root' })
export class VentaService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/ventas`;

  getAll(): Observable<Venta[]> {
    return this.http.get<Venta[]>(this.base);
  }

  getById(id: string): Observable<Venta> {
    return this.http.get<Venta>(`${this.base}/${id}`);
  }

  calcular(request: VentaCalcularRequest): Observable<CalculoVenta> {
    return this.http.post<CalculoVenta>(`${this.base}/calcular`, request);
  }

  registrar(venta: VentaCreate): Observable<{ venta: Venta; credito?: any }> {
    return this.http.post<{ venta: Venta; credito?: any }>(this.base, venta);
  }
}
