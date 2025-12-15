import { Injectable } from '@angular/core';
import {
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpInterceptor
} from '@angular/common/http';
import { Observable } from 'rxjs';
import {AuthService} from '../security/auth.service';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {
  private token: string;

  constructor(private authService :AuthService) { }

  intercept(request: HttpRequest<unknown>, next: HttpHandler): Observable<HttpEvent<unknown>> {
    this.token=sessionStorage.getItem('token');
    if(this.authService.isUserLogin()){
      request=request.clone({
        setHeaders: {
          Authorization: 'Bearer '+this.token
        }
      })
    }
    return next.handle(request);
  }
}
