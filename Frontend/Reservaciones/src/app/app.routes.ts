import { Routes } from '@angular/router';
import { authGuard, adminGuard } from './guard/auth-guard';

import { Login } from './auth/login/login';
import { Home } from './home/home';
import { ListaCuartos } from './cuartos/lista-cuartos/lista-cuartos';
import { CuartoForm } from './cuartos/cuarto-form/cuarto-form';
import { ListaReservaciones } from './reservaciones/lista-reservaciones/lista-reservaciones';
import { ReservacionForm } from './reservaciones/reservacion-form/reservacion-form';

export const routes: Routes = [
    { path: 'login', component: Login },

    { path: 'home', component: Home, canActivate: [authGuard] },

    // Cuartos: ver requiere sesión; crear/editar requiere ADMIN
    { path: 'cuartos', component: ListaCuartos, canActivate: [authGuard] },
    { path: 'cuartos/nuevo', component: CuartoForm, canActivate: [adminGuard] },
    { path: 'cuartos/editar/:id', component: CuartoForm, canActivate: [adminGuard] },

    // Reservaciones: ver y registrar requieren sesión (USER o ADMIN)
    { path: 'reservaciones', component: ListaReservaciones, canActivate: [authGuard] },
    { path: 'reservaciones/nueva', component: ReservacionForm, canActivate: [authGuard] },

    { path: '', redirectTo: 'home', pathMatch: 'full' },
    { path: '**', redirectTo: 'home' },
];
