import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { MovimientoHistorico, TipoMovimiento } from '../models/historico.model';
import { PageResponse } from '../models/producto.model';
import { RespuestaDTO } from '../models/auth.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class HistoricoService {
  private readonly API_URL = `${environment.apiUrl}/api/historico`;

  constructor(private http: HttpClient) {}

  listar(page: number, size: number, idMovimiento?: number, producto?: string): Observable<PageResponse<MovimientoHistorico>> {
    let params = new HttpParams().set('page', page).set('size', size);
    if (idMovimiento && idMovimiento > 0) {
      params = params.set('idMovimiento', idMovimiento);
    }
    if (producto && producto.trim()) {
      params = params.set('producto', producto.trim());
    }
    return this.http
      .get<RespuestaDTO<PageResponse<MovimientoHistorico>>>(this.API_URL, { params })
      .pipe(map(res => res.oData));
  }

  listarTipos(): Observable<TipoMovimiento[]> {
    return this.http
      .get<RespuestaDTO<TipoMovimiento[]>>(`${this.API_URL}/tipos`)
      .pipe(map(res => res.oData));
  }
}
