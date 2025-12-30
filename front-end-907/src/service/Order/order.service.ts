import {Injectable, OnInit} from '@angular/core';
import {Observable} from 'rxjs';
import {HttpClient} from '@angular/common/http';
import {map} from 'rxjs/operators';
import {UserDetails} from '../../model/user-details';

@Injectable({
  providedIn: 'root'
})
export class OrderService implements OnInit {



  constructor(private http: HttpClient) { }
  baseUrl="http://localhost:8080/save/order";

  ngOnInit(): void {
    }
    createOrder(orderVms):Observable<any>{
    return this.http.post<any>(this.baseUrl,{orderVms}).pipe(
      map(response => response)
    )

    }

}
