import { Routes } from '@angular/router';
import { ListaPazienti } from './features/lista-pazienti/lista-pazienti';
import { Accettazione } from './features/accettazione/accettazione';
import { StatoSio } from './features/stato-sio/stato-sio';

 


export const routes: Routes = [
    {
        path: 'accettazione',
        component: Accettazione,
    },

    {
        path: 'listaPazienti',
        component: ListaPazienti,
    },

    {
        path: 'stato',
        component: StatoSio,
    }
];