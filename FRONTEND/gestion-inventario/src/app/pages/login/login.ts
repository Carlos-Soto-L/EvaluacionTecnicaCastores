import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { finalize } from 'rxjs';
import { AuthService } from '../../services/auth.service';
import { LoginRequest } from '../../models/auth.model';
import { extractError } from '../../utils/error.util';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.scss'
})
export class LoginComponent {
  credentials: LoginRequest = { correo: '', contrasena: '' };
  errorMsg = '';
  cargando = false;

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit(): void {
    if (!this.credentials.correo || !this.credentials.contrasena) {
      this.errorMsg = 'Por favor ingresa correo y contraseña.';
      return;
    }

    this.cargando = true;
    this.errorMsg = '';

    this.authService.login(this.credentials).pipe(
      finalize(() => this.cargando = false)
    ).subscribe({
      next: token => {
        this.authService.saveToken(token);
        this.router.navigate(['/inicio']);
      },
      error: err => {
        this.errorMsg = extractError(err);
      }
    });
  }
}
