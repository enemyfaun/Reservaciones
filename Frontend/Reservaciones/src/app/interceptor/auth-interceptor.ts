import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { AuthService } from '../service/auth-service';

/**
 * Adjunta la cabecera Authorization (Basic Auth) a cada petición saliente
 * cuando existe una sesión activa.
 */
export const authInterceptor: HttpInterceptorFn = (req, next) => {
    const auth = inject(AuthService);
    const header = auth.getAuthHeader();

    if (header) {
        req = req.clone({ setHeaders: { Authorization: header } });
    }
    return next(req);
};
