import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {map} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  baseUrl="http://localhost:8080/Auth/"
  constructor(private http: HttpClient) { }

  signup(username,password):Observable<any> {
    return this.http.post<any>(this.baseUrl+'signup',{username:username,password:password}).pipe(
      map(response => response)
    )
  }

  login(username,password):Observable<any> {
    return this.http.post<any>(this.baseUrl+'login',{username:username,password:password}).pipe(
      map(response => response)
    )
  }
  isUserLogin():boolean{
    return (sessionStorage.getItem("token") != null)
     && (sessionStorage.getItem("token") !==undefined)
    && (sessionStorage.getItem("token") !=="");
  }

  logout() {
    sessionStorage.removeItem("token");
  }

}
