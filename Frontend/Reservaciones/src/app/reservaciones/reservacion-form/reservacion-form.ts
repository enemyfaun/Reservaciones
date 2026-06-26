import { CurrencyPipe } from '@angular/common';
import { Component, effect, inject, input, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import Swal from 'sweetalert2';
import { CreateReservacion } from '../../model/reservacion';
import { Cuarto } from '../../model/cuarto';
import { ReservacionService } from '../../service/reservacion-service';
import { CuartoService } from '../../service/cuarto-service';

@Component({
  selector: 'app-reservacion-form',
  imports: [FormsModule, RouterLink, CurrencyPipe],
  templateUrl: './reservacion-form.html',
  styleUrl: './reservacion-form.css',
})
export class ReservacionForm implements OnInit {
  reservacion = signal<CreateReservacion>(new CreateReservacion());
  cuartos = signal<Cuarto[]>([]);

  // Permite prellenar el cuarto desde /reservaciones/nueva?cuartoId=#
  cuartoId = input<number>();

  private service = inject(ReservacionService);
  private cuartoService = inject(CuartoService);
  private router = inject(Router);

  constructor() {
    // Si llega un cuartoId por la URL, lo asigna al formulario
    effect(() => {
      const id = this.cuartoId();
      if (id) {
        this.reservacion().cuartoId = Number(id);
      }
    });
  }

  ngOnInit(): void {
    // Solo cuartos disponibles pueden reservarse
    this.cuartoService.mostrarCuartos().subscribe({
      next: (cuartos) => this.cuartos.set(cuartos.filter((c) => c.disponible)),
      error: () => Swal.fire('Error', 'No se pudieron cargar los cuartos.', 'error'),
    });
  }

  registrar(): void {
    const dto = this.reservacion();

    if (!dto.cuartoId) {
      Swal.fire('Datos incompletos', 'Selecciona un cuarto.', 'warning');
      return;
    }
    if (!dto.fechaInicio || !dto.fechaFin) {
      Swal.fire('Datos incompletos', 'Indica las fechas de entrada y salida.', 'warning');
      return;
    }
    if (dto.fechaFin <= dto.fechaInicio) {
      Swal.fire('Fechas inválidas', 'La salida debe ser posterior a la entrada.', 'warning');
      return;
    }

    this.service.crearReservacion(dto).subscribe({
      next: () => {
        Swal.fire('Reservación registrada', 'La reservación se creó correctamente.', 'success');
        this.router.navigate(['/reservaciones']);
      },
      error: (err) => {
        const detalle = err?.error?.details || err?.error?.message || 'Revisa los datos capturados.';
        Swal.fire('No se pudo registrar', detalle, 'error');
      },
    });
  }
}
