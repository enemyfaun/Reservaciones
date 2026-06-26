import { CurrencyPipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import Swal from 'sweetalert2';
import { Reservacion } from '../../model/reservacion';
import { EstadoReservacion, ESTADOS_RESERVACION } from '../../model/estado-reservacion';
import { ReservacionService } from '../../service/reservacion-service';
import { AuthService } from '../../service/auth-service';

@Component({
  selector: 'app-lista-reservaciones',
  imports: [RouterLink, CurrencyPipe],
  templateUrl: './lista-reservaciones.html',
  styleUrl: './lista-reservaciones.css',
})
export class ListaReservaciones implements OnInit {
  readonly titulo = 'Reservaciones';
  readonly estados = ESTADOS_RESERVACION;

  reservaciones = signal<Reservacion[]>([]);
  filtroEstado = signal<EstadoReservacion | ''>('');

  private service = inject(ReservacionService);
  private auth = inject(AuthService);

  readonly esAdmin = this.auth.esAdmin;

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    const estado = this.filtroEstado() || undefined;
    this.service.mostrarReservaciones(estado).subscribe({
      next: (data) => this.reservaciones.set(data),
      error: () => Swal.fire('Error', 'No se pudieron cargar las reservaciones.', 'error'),
    });
  }

  filtrar(valor: string): void {
    this.filtroEstado.set(valor as EstadoReservacion | '');
    this.cargar();
  }

  badgeClase(estado: EstadoReservacion): string {
    switch (estado) {
      case 'CONFIRMADA':
        return 'bg-success';
      case 'CANCELADA':
        return 'bg-danger';
      default:
        return 'bg-warning text-dark';
    }
  }

  cambiarEstado(reservacion: Reservacion): void {
    Swal.fire({
      title: 'Cambiar estado',
      input: 'select',
      inputOptions: {
        PENDIENTE: 'PENDIENTE',
        CONFIRMADA: 'CONFIRMADA',
        CANCELADA: 'CANCELADA',
      },
      inputValue: reservacion.estado,
      showCancelButton: true,
      confirmButtonText: 'Actualizar',
      cancelButtonText: 'Cancelar',
    }).then((result) => {
      if (result.isConfirmed && result.value) {
        this.service.actualizarEstado(reservacion.id, result.value as EstadoReservacion).subscribe({
          next: () => {
            this.cargar();
            Swal.fire('Actualizado', 'El estado fue actualizado.', 'success');
          },
          error: (err) => {
            const detalle = err?.error?.message || 'No se pudo actualizar el estado.';
            Swal.fire('Error', detalle, 'error');
          },
        });
      }
    });
  }

  cancelar(reservacion: Reservacion): void {
    Swal.fire({
      title: '¿Cancelar reservación?',
      text: `Reservación #${reservacion.id} de ${reservacion.nombreHuesped}.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#d33',
      confirmButtonText: 'Sí, cancelar',
      cancelButtonText: 'No',
    }).then((result) => {
      if (result.isConfirmed) {
        this.service.cancelarReservacion(reservacion.id).subscribe({
          next: () => {
            this.cargar();
            Swal.fire('Cancelada', 'La reservación fue cancelada.', 'success');
          },
          error: (err) => {
            const detalle = err?.error?.message || 'No se pudo cancelar la reservación.';
            Swal.fire('Error', detalle, 'error');
          },
        });
      }
    });
  }
}
