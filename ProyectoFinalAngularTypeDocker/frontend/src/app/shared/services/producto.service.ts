import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Producto } from '../models/models';

@Injectable({ providedIn: 'root' })
export class ProductoService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/productos`;

  getAll(categoria?: string): Observable<Producto[]> {
    return categoria
      ? this.http.get<Producto[]>(this.base, { params: { categoria } })
      : this.http.get<Producto[]>(this.base);
  }

  getById(id: string): Observable<Producto> {
    return this.http.get<Producto>(`${this.base}/${id}`);
  }

  create(producto: Omit<Producto, 'id' | 'created_at'>): Observable<Producto> {
    return this.http.post<Producto>(this.base, producto);
  }

  update(id: string, updates: Partial<Producto>): Observable<Producto> {
    return this.http.put<Producto>(`${this.base}/${id}`, updates);
  }

  delete(id: string): Observable<{ deleted: boolean }> {
    return this.http.delete<{ deleted: boolean }>(`${this.base}/${id}`);
  }
}
