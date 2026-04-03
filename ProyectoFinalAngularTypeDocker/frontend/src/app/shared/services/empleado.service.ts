import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Empleado } from '../models/models';

@Injectable({ providedIn: 'root' })
export class EmpleadoService {
  private http = inject(HttpClient);
  private base = `${environment.apiUrl}/empleados`;

  getAll(): Observable<Empleado[]> {
    return this.http.get<Empleado[]>(this.base);
  }

  getById(id: string): Observable<Empleado> {
    return this.http.get<Empleado>(`${this.base}/${id}`);
  }

  create(empleado: Omit<Empleado, 'id' | 'created_at'>): Observable<Empleado> {
    return this.http.post<Empleado>(this.base, empleado);
  }

  update(id: string, updates: Partial<Empleado>): Observable<Empleado> {
    return this.http.put<Empleado>(`${this.base}/${id}`, updates);
  }

  delete(id: string): Observable<{ deleted: boolean }> {
    return this.http.delete<{ deleted: boolean }>(`${this.base}/${id}`);
  }
}
