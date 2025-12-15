import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {map} from 'rxjs/operators';
import {Contact} from '../../model/contact';

@Injectable({
  providedIn: 'root'
})
export class ContactService {
baseUrl = 'http://localhost:8080/';

  constructor(private http: HttpClient) { }

  doContact(contact:Contact):Observable<any> {
    return this.http.post<any>(this.baseUrl+'saveContact' ,contact ).pipe(map(response => response));
  }
  getAllContact():Observable<any>{
    return this.http.get<any>(this.baseUrl+'getAllContact');
  }
  getContactForLoginUser():Observable<any>{
    return this.http.get<any>(this.baseUrl+'getContactForLoginUser');
  }
  doRepliedMessage(id: number, message: string): Observable<any> {
    // Pass 'null' as the second argument so the body is empty
    return this.http.put<any>(
      this.baseUrl + 'saveRepliedMessage?id=' + id + '&message=' + message,
      null
    );
  }
}
