import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, tap } from 'rxjs';
import { LoginRequest, RespuestaDTO, LoginResponseDTO, UserInfo } from '../models/auth.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly API_URL = `${environment.apiUrl}/api/auth`;
  private readonly TOKEN_KEY = 'jwt_token';

  constructor(private http: HttpClient) {}

  login(credentials: LoginRequest): Observable<string> {
    return this.http
      .post<RespuestaDTO<LoginResponseDTO>>(`${this.API_URL}/login`, credentials)
      .pipe(
        tap(res => console.log('[Login] Respuesta del servidor:', res)),
        map(res => res.oData.sToken)
      );
  }

  saveToken(token: string): void {
    localStorage.setItem(this.TOKEN_KEY, token);
  }

  getToken(): string | null {
    return localStorage.getItem(this.TOKEN_KEY);
  }

  isAuthenticated(): boolean {
    const token = this.getToken();
    if (!token) return false;
    try {
      const payload = this.decodePayload(token);
      return payload.exp * 1000 > Date.now();
    } catch {
      return false;
    }
  }

  getUserInfo(): UserInfo | null {
    const token = this.getToken();
    if (!token) return null;
    try {
      return this.decodePayload(token) as UserInfo;
    } catch {
      return null;
    }
  }

  getRole(): number {
    return this.getUserInfo()?.idrol ?? 0;
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
  }

  private decodePayload(token: string): any {
    const base64 = token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/');
    return JSON.parse(atob(base64));
  }
}
