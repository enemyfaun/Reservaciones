import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateReservacion, Reservacion } from '../model/reservacion';
import { EstadoReservacion } from '../model/estado-reservacion';
import { API_URL } from '../environment';

/** Consume los endpoints REST de /api/v1/reservaciones del Back End. */
@Injectable({
    providedIn: 'root',
})
export class ReservacionService {
    private http = inject(HttpClient);
    private readonly urlEndPoint = `${API_URL}/api/v1/reservaciones`;

    // Listar todas, opcionalmente filtradas por estado (USER y ADMIN)
    mostrarReservaciones(estado?: EstadoReservacion): Observable<Reservacion[]> {
        let params = new HttpParams();
        if (estado) {
            params = params.set('estado', estado);
        }
        return this.http.get<Reservacion[]>(this.urlEndPoint, { params });
    }

    // Obtener una por id
    leerReservacion(id: number): Observable<Reservacion> {
        return this.http.get<Reservacion>(`${this.urlEndPoint}/${id}`);
    }

    // Listar las reservaciones de un cuarto
    mostrarPorCuarto(cuartoId: number): Observable<Reservacion[]> {
        return this.http.get<Reservacion[]>(`${this.urlEndPoint}/cuarto/${cuartoId}`);
    }

    // Registrar una reservación (USER y ADMIN)
    crearReservacion(dto: CreateReservacion): Observable<Reservacion> {
        return this.http.post<Reservacion>(this.urlEndPoint, dto);
    }

    // Cambiar el estado de una reservación (ADMIN)
    actualizarEstado(id: number, estado: EstadoReservacion): Observable<Reservacion> {
        return this.http.patch<Reservacion>(`${this.urlEndPoint}/${id}/estado`, { estado });
    }

    // Cancelar (cancelación lógica) una reservación (ADMIN)
    cancelarReservacion(id: number): Observable<void> {
        return this.http.delete<void>(`${this.urlEndPoint}/${id}`);
    }
}
