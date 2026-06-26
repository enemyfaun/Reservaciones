import { CurrencyPipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import Swal from 'sweetalert2';
import { Cuarto } from '../../model/cuarto';
import { CuartoService } from '../../service/cuarto-service';
import { AuthService } from '../../service/auth-service';

@Component({
  selector: 'app-lista-cuartos',
  imports: [RouterLink, CurrencyPipe],
  templateUrl: './lista-cuartos.html',
  styleUrl: './lista-cuartos.css',
})
export class ListaCuartos implements OnInit {
  readonly titulo = 'Cuartos';
  cuartos = signal<Cuarto[]>([]);

  private service = inject(CuartoService);
  private auth = inject(AuthService);
  private router = inject(Router);

  readonly esAdmin = this.auth.esAdmin;

  ngOnInit(): void {
    this.cargarCuartos();
  }

  private cargarCuartos(): void {
    this.service.mostrarCuartos().subscribe({
      next: (cuartos) => this.cuartos.set(cuartos),
      error: () => Swal.fire('Error', 'No se pudieron cargar los cuartos.', 'error'),
    });
  }

  cambiarDisponibilidad(cuarto: Cuarto): void {
    this.service.cambiarDisponibilidad(cuarto.id, !cuarto.disponible).subscribe({
      next: () => this.cargarCuartos(),
      error: () => Swal.fire('Error', 'No se pudo cambiar la disponibilidad.', 'error'),
    });
  }

  eliminar(id: number): void {
    Swal.fire({
      title: '¿Eliminar cuarto?',
      text: 'Esta acción no se puede deshacer.',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#d33',
      confirmButtonText: 'Sí, eliminar',
      cancelButtonText: 'Cancelar',
    }).then((result) => {
      if (result.isConfirmed) {
        this.service.eliminarCuarto(id).subscribe({
          next: () => {
            this.cargarCuartos();
            Swal.fire('Eliminado', 'El cuarto fue eliminado.', 'success');
          },
          error: () => Swal.fire('Error', 'No se pudo eliminar el cuarto.', 'error'),
        });
      }
    });
  }

  reservar(cuarto: Cuarto): void {
    this.router.navigate(['/reservaciones/nueva'], { queryParams: { cuartoId: cuarto.id } });
  }
}
