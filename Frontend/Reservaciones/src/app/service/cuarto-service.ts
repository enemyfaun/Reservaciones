import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Cuarto } from '../model/cuarto';
import { API_URL } from '../environment';

/** Consume los endpoints REST de /api/v1/cuartos del Back End. */
@Injectable({
    providedIn: 'root',
})
export class CuartoService {
    private http = inject(HttpClient);
    private readonly urlEndPoint = `${API_URL}/api/v1/cuartos`;

    // Listar todos (USER y ADMIN)
    mostrarCuartos(): Observable<Cuarto[]> {
        return this.http.get<Cuarto[]>(this.urlEndPoint);
    }

    // Obtener uno por id
    leerCuarto(id: number): Observable<Cuarto> {
        return this.http.get<Cuarto>(`${this.urlEndPoint}/${id}`);
    }

    // Crear (ADMIN)
    crearCuarto(cuarto: Cuarto): Observable<Cuarto> {
        return this.http.post<Cuarto>(this.urlEndPoint, cuarto);
    }

    // Actualizar (ADMIN)
    actualizarCuarto(cuarto: Cuarto): Observable<Cuarto> {
        return this.http.put<Cuarto>(`${this.urlEndPoint}/${cuarto.id}`, cuarto);
    }

    // Cambiar disponibilidad (ADMIN)
    cambiarDisponibilidad(id: number, disponible: boolean): Observable<Cuarto> {
        return this.http.patch<Cuarto>(`${this.urlEndPoint}/${id}/disponibilidad`, { disponible });
    }

    // Eliminar (ADMIN)
    eliminarCuarto(id: number): Observable<void> {
        return this.http.delete<void>(`${this.urlEndPoint}/${id}`);
    }
}
