/** Estados posibles de una reservación (enum EstadoReservacion del Back End). */
export type EstadoReservacion = 'PENDIENTE' | 'CONFIRMADA' | 'CANCELADA';

export const ESTADOS_RESERVACION: EstadoReservacion[] = [
    'PENDIENTE',
    'CONFIRMADA',
    'CANCELADA',
];
