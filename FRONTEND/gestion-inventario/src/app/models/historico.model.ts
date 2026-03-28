export interface MovimientoHistorico {
  idMovimientoInventario: number;
  producto: string;
  usuario: string;
  tipoMovimiento: string;
  cantidad: number;
  fecha: string;
}

export interface TipoMovimiento {
  idMovimiento: number;
  movimiento: string;
}
