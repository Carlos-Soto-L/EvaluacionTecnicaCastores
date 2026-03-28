import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';
import { UserInfo } from '../../models/auth.model';

@Component({
  selector: 'app-inicio',
  standalone: true,
  templateUrl: './inicio.html',
  styleUrl: './inicio.scss'
})
export class InicioComponent implements OnInit {
  userInfo: UserInfo | null = null;
  readonly ADMIN = 1;
  readonly ALMACENISTA = 2;

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    this.userInfo = this.authService.getUserInfo();
  }

  irAInventario(): void {
    this.router.navigate(['/inventario']);
  }

  irAHistorico(): void {
    this.router.navigate(['/historico']);
  }

  cerrarSesion(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}
