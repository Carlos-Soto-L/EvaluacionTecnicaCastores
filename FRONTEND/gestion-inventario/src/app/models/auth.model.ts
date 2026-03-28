export interface LoginRequest {
  correo: string;
  contrasena: string;
}

export interface RespuestaDTO<T> {
  iCode: number;
  sMessage: string;
  oData: T;
  aErrors: any[] | null;
}

export interface LoginResponseDTO {
  sToken: string;
}

export interface UserInfo {
  sub: string;
  nombre: string;
  correo: string;
  idrol: number;
  idUsuario: number;
  exp: number;
}
