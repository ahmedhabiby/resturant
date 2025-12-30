import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {map} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class HistoryService {
baseURL : string="http://localhost:8080/"
  constructor(private http:HttpClient) { }

  getOrdersFromDateToDate(dateFrom,dateTo,page,size):Observable<any>{
  return this.http.get<any>(this.baseURL+'getOrdersFromTo?dateFrom='+dateFrom+'T00:00:00'+'&dateTo='+dateTo+"T23:59:59"+'&page='+page+'&size='+size).pipe(
    map(response => response)
  )
  }
 getOrdersByUserId(page,size):Observable<any>{
  return this.http.get<any>(this.baseURL+'getOrdersByUserId?'+'page='+page+'&size='+size).pipe(
    map(response => response)
  )
 }
 SortAscendingBasedOnCreatedAt(page,size):Observable<any>{
  return this.http.get<any>(this.baseURL+'getOrdersByCreatedAtThatOrderedAce?'+'page='+page+'&size='+size).pipe(
    map(response => response)
  )
 }
  SortDescendingBasedOnCreatedAt(page,size):Observable<any>{
    return this.http.get<any>(this.baseURL+'getOrdersByCreatedAtThatOrderedDesc?'+'page='+page+'&size='+size).pipe(
      map(response => response)
    )
  }
  SortAscendingBasedOnUpdatedAt(page,size):Observable<any>{
    return this.http.get<any>(this.baseURL+'getOrdersByUpdatedAtThatOrderedAse?'+'page='+page+'&size='+size).pipe(
      map(response => response)
    )
  }
  SortDescendingBasedOnUpdatedAt(page,size):Observable<any>{
    return this.http.get<any>(this.baseURL+'getOrdersByUpdatedAtThatOrderedDesc?'+'page='+page+'&size='+size).pipe(
      map(response => response)
    )
  }
}
