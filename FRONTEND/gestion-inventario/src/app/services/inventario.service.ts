import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Producto, PageResponse, ProductoInput, EntradaInput, SalidaInput } from '../models/producto.model';
import { RespuestaDTO } from '../models/auth.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class InventarioService {
  private readonly API_URL = `${environment.apiUrl}/api/inventario`;

  constructor(private http: HttpClient) {}

  listar(page: number, size: number, producto?: string): Observable<PageResponse<Producto>> {
    let params = new HttpParams().set('page', page).set('size', size);
    if (producto && producto.trim()) {
      params = params.set('producto', producto.trim());
    }
    return this.http
      .get<RespuestaDTO<PageResponse<Producto>>>(this.API_URL, { params })
      .pipe(map(res => res.oData));
  }

  agregar(dto: ProductoInput): Observable<Producto> {
    return this.http
      .post<RespuestaDTO<Producto>>(this.API_URL, dto)
      .pipe(map(res => res.oData));
  }

  entrada(dto: EntradaInput): Observable<Producto> {
    return this.http
      .post<RespuestaDTO<Producto>>(`${this.API_URL}/entrada`, dto)
      .pipe(map(res => res.oData));
  }

  salida(dto: SalidaInput): Observable<Producto> {
    return this.http
      .post<RespuestaDTO<Producto>>(`${this.API_URL}/salida`, dto)
      .pipe(map(res => res.oData));
  }

  baja(id: number): Observable<void> {
    return this.http
      .patch<RespuestaDTO<void>>(`${this.API_URL}/${id}/baja`, {})
      .pipe(map(() => void 0));
  }

  reactivar(id: number): Observable<void> {
    return this.http
      .patch<RespuestaDTO<void>>(`${this.API_URL}/${id}/reactivar`, {})
      .pipe(map(() => void 0));
  }
}
