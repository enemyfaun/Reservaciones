/** Respuesta de GET /api/v1/auth/me */
export interface UsuarioActual {
    username: string;
    roles: string[];
}
