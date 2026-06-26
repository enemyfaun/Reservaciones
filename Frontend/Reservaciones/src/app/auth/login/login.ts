import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { AuthService } from '../../service/auth-service';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  private auth = inject(AuthService);
  private router = inject(Router);

  username = signal('');
  password = signal('');
  cargando = signal(false);

  iniciarSesion(): void {
    if (!this.username() || !this.password()) {
      Swal.fire('Datos incompletos', 'Ingresa usuario y contraseña.', 'warning');
      return;
    }

    this.cargando.set(true);
    this.auth.login(this.username(), this.password()).subscribe({
      next: (usuario) => {
        this.cargando.set(false);
        Swal.fire({
          icon: 'success',
          title: `Bienvenido, ${usuario.username}`,
          timer: 1200,
          showConfirmButton: false,
        });
        this.router.navigate(['/home']);
      },
      error: (err) => {
        this.cargando.set(false);
        const msg =
          err.status === 401
            ? 'Usuario o contraseña incorrectos.'
            : 'No se pudo conectar con el servidor.';
        Swal.fire('Error de autenticación', msg, 'error');
      },
    });
  }
}
