import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../service/auth-service';

/** Permite el paso solo si hay un usuario autenticado; si no, redirige a /login. */
export const authGuard: CanActivateFn = () => {
    const auth = inject(AuthService);
    const router = inject(Router);

    if (auth.estaAutenticado()) {
        return true;
    }
    return router.createUrlTree(['/login']);
};

/** Permite el paso solo a usuarios con rol ADMIN. */
export const adminGuard: CanActivateFn = () => {
    const auth = inject(AuthService);
    const router = inject(Router);

    if (!auth.estaAutenticado()) {
        return router.createUrlTree(['/login']);
    }
    if (!auth.esAdmin()) {
        return router.createUrlTree(['/home']);
    }
    return true;
};
