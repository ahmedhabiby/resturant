import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {map} from 'rxjs/operators';
import {UserDetails} from '../../model/user-details';

@Injectable({
  providedIn: 'root'
})
export class UserDetailsService {
baseUrl: string = 'http://localhost:8080/';
  constructor(private http: HttpClient) { }

  getUserDetils():Observable<any>{
    return this.http.get<any>(this.baseUrl+'getUserDetails').pipe(
      map(response => response)
    )
  }
  saveUserDetails(userDetails:UserDetails):Observable<any>{
    return this.http.post<any>(this.baseUrl+'saveUserDetails', userDetails).pipe(
      map(response => response)
    )
  }
}
