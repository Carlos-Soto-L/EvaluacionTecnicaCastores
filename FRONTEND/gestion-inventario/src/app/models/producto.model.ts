export interface Producto {
  idProducto: number;
  nombre: string;
  precio: number;
  cantidad: number;
  estatus: boolean;
}

export interface PageResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}

export interface ProductoInput {
  nombre: string;
  precio: number | null;
}

export interface EntradaInput {
  idProducto: number;
  cantidad: number;
}

export interface SalidaInput {
  idProducto: number;
  cantidad: number;
}
