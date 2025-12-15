import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {Product} from '../../model/product';
import {map} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  constructor(private http: HttpClient) { }
  baseUrl='http://localhost:8080/'
  getProducts(page,size):Observable<any>{

    return this.http.get<any>(this.baseUrl+"get/products?page="+page+"&&size="+size).pipe(
      map(response => response)
    )

}
  getProductsByCategoryId(id:number,page,size): Observable<any>{
    return this.http.get<any>(this.baseUrl+"get/products/"+id+"?page="+page+"&&size="+size).pipe(
      map(response => response)
    )
  }
  getProductsByName(name:string,page,size): Observable<any>{
    return this.http.get<any>(this.baseUrl+"get/product/"+name+"?page="+page+"&&size="+size).pipe(
      map(response => response)
    )
  }
  update(product:Product):Observable<any>{
    return this.http.put<any>(this.baseUrl+"update/product",product).pipe(
      map(response => response)
    )
  }
  getProductById(id):Observable<any>{
    return this.http.get<any>(this.baseUrl+'get/product?id='+id);
  }
  deleteProduct(id):Observable<any>{
    return this.http.delete<any>(this.baseUrl+'delete/product?id='+id);
  }
  addProduct(product:Product):Observable<any>{
    return this.http.post<any>(this.baseUrl+'save/product',product).pipe(
      map(response => response)
    )
  }
}
