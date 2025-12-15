import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {Chef} from '../../model/chef';
import {map} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ChefService {

  constructor(private http: HttpClient) { }
  baseUrl = 'http://localhost:8080/chefs';

  getAllChefs():Observable<any>{
    return this.http.get<any>(this.baseUrl+"?page=1&&size=112").pipe(map(response => response));
  }
}
