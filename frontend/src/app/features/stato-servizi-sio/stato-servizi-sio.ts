import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { ApiResponse } from '../../core/generics/ApiResponse.model';
import { IStatoServiziSio } from './stato-servizi-sio.models';

@Service()
export class StatoServiziSio {
    
    private http = inject(HttpClient)


    public getSioHealth(){
        this.http.get<ApiResponse<IStatoServiziSio>>(`http://localhost:8080/actuator/health`)
    }
}
