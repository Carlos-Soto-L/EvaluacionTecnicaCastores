import { Component, OnInit, DestroyRef, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { DecimalPipe } from '@angular/common';
import { Router } from '@angular/router';
import { Subject, finalize, debounceTime, distinctUntilChanged } from 'rxjs';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { InventarioService } from '../../services/inventario.service';
import { AuthService } from '../../services/auth.service';
import { Producto, PageResponse, ProductoInput } from '../../models/producto.model';
import { extractError } from '../../utils/error.util';

@Component({
  selector: 'app-inventario',
  standalone: true,
  imports: [FormsModule, DecimalPipe],
  templateUrl: './inventario.html',
  styleUrl: './inventario.scss'
})
export class InventarioComponent implements OnInit {
  readonly ADMIN = 1;
  readonly ALMACENISTA = 2;

  rol = 0;
  nombreUsuario = '';

  productos: Producto[] = [];
  totalElements = 0;
  totalPages = 0;
  currentPage = 0;
  pageSize = 5;
  pageSizes = [5, 10, 15];
  cargando = false;
  errorGeneral = '';
  busquedaProducto = '';

  private readonly destroyRef = inject(DestroyRef);
  private readonly searchSubject = new Subject<string>();

  // Dialogo Agregar producto
  mostrarDialogoAgregar = false;
  formAgregar: ProductoInput = { nombre: '', precio: null };
  errorAgregar = '';
  guardandoAgregar = false;

  // Dialogo Entrada
  mostrarDialogoEntrada = false;
  productoEntrada: Producto | null = null;
  cantidadEntrada: number | null = null;
  errorEntrada = '';
  guardandoEntrada = false;

  // Dialogo Salida
  mostrarDialogoSalida = false;
  productoSalida: Producto | null = null;
  cantidadSalida: number | null = null;
  errorSalida = '';
  guardandoSalida = false;

  // Confirmacion Baja
  mostrarConfirmBaja = false;
  productoBaja: Producto | null = null;
  guardandoBaja = false;
  errorBaja = '';

  // Confirmacion Activar
  mostrarConfirmActivar = false;
  productoActivar: Producto | null = null;
  guardandoActivar = false;
  errorActivar = '';

  // Alertas
  toastMensaje = '';
  toastTipo: 'success' | 'error' = 'success';
  toastVisible = false;
  private toastTimer: ReturnType<typeof setTimeout> | null = null;

  constructor(
    private inventarioService: InventarioService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const info = this.authService.getUserInfo();
    this.rol = info?.idrol ?? 0;
    this.nombreUsuario = info?.nombre ?? '';

    this.searchSubject.pipe(
      debounceTime(400),
      distinctUntilChanged(),
      takeUntilDestroyed(this.destroyRef)
    ).subscribe(() => {
      this.currentPage = 0;
      this.cargarProductos();
    });

    this.cargarProductos();
  }

  // ---- Inventario ----

  cargarProductos(): void {
    this.cargando = true;
    this.errorGeneral = '';
    this.inventarioService.listar(this.currentPage, this.pageSize, this.busquedaProducto).pipe(
      finalize(() => this.cargando = false)
    ).subscribe({
      next: (page: PageResponse<Producto>) => {
        this.productos = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
      },
      error: err => {
        this.errorGeneral = extractError(err);
      }
    });
  }

  cambiarPagina(pagina: number): void {
    if (pagina < 0 || pagina >= this.totalPages) return;
    this.currentPage = pagina;
    this.cargarProductos();
  }

  cambiarTamanoPagina(nuevoSize: number): void {
    this.pageSize = nuevoSize;
    this.currentPage = 0;
    this.cargarProductos();
  }

  onBusquedaChange(valor: string): void {
    this.busquedaProducto = valor;
    this.searchSubject.next(valor);
  }

  get paginas(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i);
  }

  // ---- Agregar producto ----

  abrirDialogoAgregar(): void {
    this.formAgregar = { nombre: '', precio: null };
    this.errorAgregar = '';
    this.mostrarDialogoAgregar = true;
  }

  cerrarDialogoAgregar(): void {
    this.mostrarDialogoAgregar = false;
  }

  confirmarAgregar(): void {
    this.errorAgregar = '';

    if (!this.formAgregar.nombre?.trim()) {
      this.errorAgregar = 'El nombre del producto es obligatorio.';
      return;
    }

    const precio = parseFloat(String(this.formAgregar.precio));
    if (this.formAgregar.precio === null || isNaN(precio) || precio < 0.01) {
      this.errorAgregar = 'El precio debe ser mayor a 0.';
      return;
    }

    this.guardandoAgregar = true;
    this.inventarioService.agregar({ nombre: this.formAgregar.nombre.trim(), precio }).pipe(
      finalize(() => this.guardandoAgregar = false)
    ).subscribe({
      next: () => {
        this.mostrarDialogoAgregar = false;
        this.currentPage = 0;
        this.cargarProductos();
        this.mostrarToast('Producto agregado exitosamente.');
      },
      error: err => {
        this.errorAgregar = extractError(err);
      }
    });
  }

  // ---- Entrada ----

  abrirDialogoEntrada(producto: Producto): void {
    this.productoEntrada = producto;
    this.cantidadEntrada = null;
    this.errorEntrada = '';
    this.mostrarDialogoEntrada = true;
  }

  cerrarDialogoEntrada(): void {
    this.mostrarDialogoEntrada = false;
    this.productoEntrada = null;
  }

  get nuevaCantidadEntrada(): number | null {
    if (this.cantidadEntrada === null || this.cantidadEntrada === undefined) return null;
    return (this.productoEntrada?.cantidad ?? 0) + this.cantidadEntrada;
  }

  confirmarEntrada(): void {
    this.errorEntrada = '';
    const cantidad = parseInt(String(this.cantidadEntrada), 10);

    if (this.cantidadEntrada === null || isNaN(cantidad) || cantidad <= 0) {
      this.errorEntrada = 'La cantidad debe ser mayor a 0.';
      return;
    }
    if (!this.productoEntrada) return;

    this.guardandoEntrada = true;
    this.inventarioService.entrada({ idProducto: this.productoEntrada.idProducto, cantidad }).pipe(
      finalize(() => this.guardandoEntrada = false)
    ).subscribe({
      next: () => {
        this.mostrarDialogoEntrada = false;
        this.productoEntrada = null;
        this.cargarProductos();
        this.mostrarToast('Entrada registrada exitosamente.');
      },
      error: err => {
        this.errorEntrada = extractError(err);
      }
    });
  }

  // ---- Salida ----

  abrirDialogoSalida(producto: Producto): void {
    this.productoSalida = producto;
    this.cantidadSalida = null;
    this.errorSalida = '';
    this.mostrarDialogoSalida = true;
  }

  cerrarDialogoSalida(): void {
    this.mostrarDialogoSalida = false;
    this.productoSalida = null;
  }

  get nuevaCantidadSalida(): number | null {
    if (this.cantidadSalida === null || this.cantidadSalida === undefined) return null;
    return (this.productoSalida?.cantidad ?? 0) - this.cantidadSalida;
  }

  get salidaExcedeStock(): boolean {
    return this.nuevaCantidadSalida !== null && this.nuevaCantidadSalida < 0;
  }

  confirmarSalida(): void {
    this.errorSalida = '';
    const cantidad = parseInt(String(this.cantidadSalida), 10);

    if (this.cantidadSalida === null || isNaN(cantidad) || cantidad <= 0) {
      this.errorSalida = 'La cantidad debe ser mayor a 0.';
      return;
    }
    if (!this.productoSalida) return;
    if (cantidad > this.productoSalida.cantidad) {
      this.errorSalida = `No hay suficiente inventario. Disponible: ${this.productoSalida.cantidad}`;
      return;
    }

    this.guardandoSalida = true;
    this.inventarioService.salida({ idProducto: this.productoSalida.idProducto, cantidad }).pipe(
      finalize(() => this.guardandoSalida = false)
    ).subscribe({
      next: () => {
        this.mostrarDialogoSalida = false;
        this.productoSalida = null;
        this.cargarProductos();
        this.mostrarToast('Salida registrada exitosamente.');
      },
      error: err => {
        this.errorSalida = extractError(err);
      }
    });
  }

  // ---- Baja ----

  abrirConfirmBaja(producto: Producto): void {
    this.productoBaja = producto;
    this.errorBaja = '';
    this.mostrarConfirmBaja = true;
  }

  cerrarConfirmBaja(): void {
    this.mostrarConfirmBaja = false;
    this.productoBaja = null;
    this.errorBaja = '';
  }

  confirmarBaja(): void {
    if (!this.productoBaja) return;
    this.errorBaja = '';
    this.guardandoBaja = true;
    this.inventarioService.baja(this.productoBaja.idProducto).pipe(
      finalize(() => this.guardandoBaja = false)
    ).subscribe({
      next: () => {
        this.mostrarConfirmBaja = false;
        this.productoBaja = null;
        this.cargarProductos();
        this.mostrarToast('Producto dado de baja exitosamente.');
      },
      error: err => {
        this.errorBaja = extractError(err);
      }
    });
  }

  // ---- Activar ----

  abrirConfirmActivar(producto: Producto): void {
    this.productoActivar = producto;
    this.errorActivar = '';
    this.mostrarConfirmActivar = true;
  }

  cerrarConfirmActivar(): void {
    this.mostrarConfirmActivar = false;
    this.productoActivar = null;
    this.errorActivar = '';
  }

  confirmarActivar(): void {
    if (!this.productoActivar) return;
    this.errorActivar = '';
    this.guardandoActivar = true;
    this.inventarioService.reactivar(this.productoActivar.idProducto).pipe(
      finalize(() => this.guardandoActivar = false)
    ).subscribe({
      next: () => {
        this.mostrarConfirmActivar = false;
        this.productoActivar = null;
        this.cargarProductos();
        this.mostrarToast('Producto activado exitosamente.');
      },
      error: err => {
        this.errorActivar = extractError(err);
      }
    });
  }

  irAInicio(): void {
    this.router.navigate(['/inicio']);
  }

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  mostrarToast(mensaje: string, tipo: 'success' | 'error' = 'success'): void {
    if (this.toastTimer) clearTimeout(this.toastTimer);
    this.toastMensaje = mensaje;
    this.toastTipo = tipo;
    this.toastVisible = true;
    this.toastTimer = setTimeout(() => { this.toastVisible = false; }, 3500);
  }
}
