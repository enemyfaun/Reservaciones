import { EstadoReservacion } from './estado-reservacion';

/** Reservación devuelta por la API. Coincide con ReservacionDTO del Back End. */
export class Reservacion {
    id: number = 0;
    cuartoId: number = 0;
    numeroCuarto: number = 0;
    tipoCuarto: string = '';
    nombreHuesped: string = '';
    usuarioRegistro: string = '';
    fechaInicio: string = '';
    fechaFin: string = '';
    estado: EstadoReservacion = 'PENDIENTE';
    precioTotal: number = 0;
    fechaCreacion: string = '';
}

/** Datos para registrar una reservación (CreateReservacionDTO del Back End). */
export class CreateReservacion {
    cuartoId: number | null = null;
    nombreHuesped: string = '';
    fechaInicio: string = '';
    fechaFin: string = '';
}
