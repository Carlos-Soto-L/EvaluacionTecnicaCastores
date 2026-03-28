import { Component, OnInit, DestroyRef, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { DatePipe } from '@angular/common';
import { Router } from '@angular/router';
import { Subject, finalize, debounceTime, distinctUntilChanged } from 'rxjs';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { HistoricoService } from '../../services/historico.service';
import { AuthService } from '../../services/auth.service';
import { MovimientoHistorico, TipoMovimiento } from '../../models/historico.model';
import { PageResponse } from '../../models/producto.model';
import { extractError } from '../../utils/error.util';

@Component({
  selector: 'app-historico',
  standalone: true,
  imports: [FormsModule, DatePipe],
  templateUrl: './historico.html',
  styleUrl: './historico.scss'
})
export class HistoricoComponent implements OnInit {
  nombreUsuario = '';

  movimientos: MovimientoHistorico[] = [];
  tiposMovimiento: TipoMovimiento[] = [];
  idMovimientoFiltro = 0;

  totalElements = 0;
  totalPages = 0;
  currentPage = 0;
  pageSize = 5;
  pageSizes = [5, 10, 15];
  cargando = false;
  cargandoTipos = false;
  errorGeneral = '';
  errorTipos = '';
  busquedaProducto = '';

  private readonly destroyRef = inject(DestroyRef);
  private readonly searchSubject = new Subject<string>();

  constructor(
    private historicoService: HistoricoService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const info = this.authService.getUserInfo();
    this.nombreUsuario = info?.nombre ?? '';

    this.searchSubject.pipe(
      debounceTime(400),
      distinctUntilChanged(),
      takeUntilDestroyed(this.destroyRef)
    ).subscribe(() => {
      this.currentPage = 0;
      this.cargarMovimientos();
    });

    this.cargarTipos();
    this.cargarMovimientos();
  }

  cargarTipos(): void {
    this.cargandoTipos = true;
    this.errorTipos = '';
    this.historicoService.listarTipos().pipe(
      finalize(() => this.cargandoTipos = false)
    ).subscribe({
      next: tipos => {
        this.tiposMovimiento = tipos;
      },
      error: err => {
        this.errorTipos = extractError(err);
      }
    });
  }

  cargarMovimientos(): void {
    this.cargando = true;
    this.errorGeneral = '';
    this.historicoService.listar(this.currentPage, this.pageSize, this.idMovimientoFiltro, this.busquedaProducto).pipe(
      finalize(() => this.cargando = false)
    ).subscribe({
      next: (page: PageResponse<MovimientoHistorico>) => {
        this.movimientos = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
      },
      error: err => {
        this.errorGeneral = extractError(err);
      }
    });
  }

  aplicarFiltro(): void {
    this.currentPage = 0;
    this.cargarMovimientos();
  }

  onBusquedaChange(valor: string): void {
    this.busquedaProducto = valor;
    this.searchSubject.next(valor);
  }

  cambiarPagina(pagina: number): void {
    if (pagina < 0 || pagina >= this.totalPages) return;
    this.currentPage = pagina;
    this.cargarMovimientos();
  }

  cambiarTamanoPagina(): void {
    this.currentPage = 0;
    this.cargarMovimientos();
  }

  get paginas(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i);
  }

  irAInicio(): void {
    this.router.navigate(['/inicio']);
  }

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
