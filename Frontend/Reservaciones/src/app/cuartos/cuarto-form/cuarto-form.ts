import { Component, inject, input, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import Swal from 'sweetalert2';
import { Cuarto } from '../../model/cuarto';
import { CuartoService } from '../../service/cuarto-service';

@Component({
  selector: 'app-cuarto-form',
  imports: [FormsModule, RouterLink],
  templateUrl: './cuarto-form.html',
  styleUrl: './cuarto-form.css',
})
export class CuartoForm implements OnInit {
  cuarto = signal<Cuarto>(new Cuarto());

  // Llega como parámetro de ruta /cuartos/editar/:id (withComponentInputBinding)
  id = input<number>();

  private service = inject(CuartoService);
  private router = inject(Router);

  get esEdicion(): boolean {
    return !!this.id();
  }

  ngOnInit(): void {
    const idParam = this.id();
    if (idParam) {
      this.service.leerCuarto(idParam).subscribe({
        next: (cuarto) => this.cuarto.set(cuarto),
        error: () => Swal.fire('Error', 'No se encontró el cuarto.', 'error'),
      });
    }
  }

  guardar(): void {
    const peticion = this.esEdicion
      ? this.service.actualizarCuarto(this.cuarto())
      : this.service.crearCuarto(this.cuarto());

    peticion.subscribe({
      next: () => {
        Swal.fire(
          this.esEdicion ? 'Cuarto actualizado' : 'Cuarto registrado',
          'La operación se realizó correctamente.',
          'success'
        );
        this.router.navigate(['/cuartos']);
      },
      error: (err) => {
        const detalle = err?.error?.details || err?.error?.message || 'Revisa los datos capturados.';
        Swal.fire('No se pudo guardar', detalle, 'error');
      },
    });
  }
}
