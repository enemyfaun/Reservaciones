import { HttpClient } from '@angular/common/http';
import { computed, inject, Injectable, signal } from '@angular/core';
import { Observable, tap } from 'rxjs';
import { UsuarioActual } from '../model/usuario-actual';
import { API_URL } from '../environment';

interface SesionGuardada {
    basic: string;
    usuario: UsuarioActual;
}

/**
 * Maneja la autenticación contra el Back End (HTTP Basic Auth).
 * Guarda las credenciales codificadas y el usuario en sessionStorage,
 * de modo que el interceptor pueda adjuntarlas en cada petición.
 */
@Injectable({
    providedIn: 'root',
})
export class AuthService {
    private http = inject(HttpClient);
    private readonly meUrl = `${API_URL}/api/v1/auth/me`;
    private static readonly STORAGE_KEY = 'reservaciones-auth';

    // Estado reactivo del usuario autenticado
    readonly usuario = signal<UsuarioActual | null>(this.cargarSesion()?.usuario ?? null);
    readonly estaAutenticado = computed(() => this.usuario() !== null);
    readonly esAdmin = computed(() => this.usuario()?.roles.includes('ROLE_ADMIN') ?? false);

    /**
     * Valida las credenciales pidiendo /auth/me con cabecera Basic.
     * Si son correctas, persiste la sesión.
     */
    login(username: string, password: string): Observable<UsuarioActual> {
        const basic = 'Basic ' + btoa(`${username}:${password}`);
        return this.http
            .get<UsuarioActual>(this.meUrl, { headers: { Authorization: basic } })
            .pipe(
                tap((usuario) => {
                    const sesion: SesionGuardada = { basic, usuario };
                    sessionStorage.setItem(AuthService.STORAGE_KEY, JSON.stringify(sesion));
                    this.usuario.set(usuario);
                })
            );
    }

    logout(): void {
        sessionStorage.removeItem(AuthService.STORAGE_KEY);
        this.usuario.set(null);
    }

    /** Cabecera Authorization a usar por el interceptor (o null si no hay sesión). */
    getAuthHeader(): string | null {
        return this.cargarSesion()?.basic ?? null;
    }

    private cargarSesion(): SesionGuardada | null {
        const raw = sessionStorage.getItem(AuthService.STORAGE_KEY);
        return raw ? (JSON.parse(raw) as SesionGuardada) : null;
    }
}
