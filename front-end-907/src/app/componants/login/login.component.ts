import { Component, OnInit } from '@angular/core';
import {AuthService} from '../../../service/security/auth.service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  constructor(private authService :AuthService,private router:Router) { }

  messageEn="";
  messageAr="";
  ngOnInit(): void {
  }
  login(username,password){
    if(!this.validateInput(username,password)){
      setTimeout(() => {
        this.messageAr = "";
        this.messageEn = "";
      }, 3000);
      return;
    }
    this.authService.login(username,password).subscribe(response=>{
      sessionStorage.setItem("token",response.token);
      this.router.navigateByUrl('/products');
    })
  }
  validateInput(username,password): boolean{
    if(!username){
      this.messageAr='الاسم لا يجب ان يكون فارغ'
      this.messageEn='name must not be empty'
      return false;
    }
    if(!password){
      this.messageAr='كلمة المرور لا يجب ان يكون فارغ'
      this.messageEn='password must not be empty'
      return false;
    }
    return true;
  }

}
