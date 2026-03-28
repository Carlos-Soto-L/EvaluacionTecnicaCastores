export function extractError(err: any): string {
  const body = err?.error;

  if (!body) {
    return 'No se pudo conectar con el servidor.';
  }

  if (Array.isArray(body.aErrors) && body.aErrors.length > 0) {
    return body.aErrors.map((e: any) => e.sError).join(' — ');
  }

  return body.sMessage ?? 'Ocurrió un error inesperado.';
}
