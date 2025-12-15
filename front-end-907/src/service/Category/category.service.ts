import { Injectable } from '@angular/core';
import {Observable} from 'rxjs';
import {Category} from '../../model/category';
import {HttpClient} from '@angular/common/http';
import {map} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class CategoryService {

  constructor(private http: HttpClient) { }
  baseUrl = 'http://localhost:8080/get/categories';
  getCategories(): Observable<any>{
    return this.http.get<any>(this.baseUrl).pipe(map(response => response));
  }
}
