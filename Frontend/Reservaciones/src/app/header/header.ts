import { Component, inject } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../service/auth-service';

@Component({
  selector: 'app-header',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './header.html',
  styleUrl: './header.css',
})
export class Header {
  private auth = inject(AuthService);
  private router = inject(Router);

  // Señales expuestas al template
  readonly usuario = this.auth.usuario;
  readonly estaAutenticado = this.auth.estaAutenticado;
  readonly esAdmin = this.auth.esAdmin;

  cerrarSesion(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
