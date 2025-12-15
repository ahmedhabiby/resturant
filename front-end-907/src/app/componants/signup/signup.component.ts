import { Component, OnInit } from '@angular/core';
import {AuthService} from '../../../service/security/auth.service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-signup',
  templateUrl: './signup.component.html',
  styleUrls: ['./signup.component.css']
})
export class SignupComponent implements OnInit {
  messageAr="";
  messageEn="";

  constructor(private authService :AuthService,private router:Router) { }

  ngOnInit(): void {

  }
  createAccount(username , password,confirmPassword){
    if(!this.validateInput(username, password,confirmPassword)){
      setTimeout(() => {
        this.messageAr = "";
        this.messageEn = "";
      }, 3000);
      return;
    }

    this.authService.signup(username, password).subscribe({
      next: response => {
        console.log('Signup response:', response);
        sessionStorage.setItem("token", response.token);
        this.router.navigateByUrl("/login");
      },
      error: err => console.error('Signup failed:', err)
    });

  }

  validateInput(username,password,confirmPassword):boolean {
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
    if(!confirmPassword){
      this.messageAr='تأكيد كلمة المرور لا يجب ان يكون فارغ'
      this.messageEn='confirmed password must not be empty'
      return false;
    }
    if(confirmPassword != password){
      this.messageAr='تأكيد كلمة المرور  يجب ان يساوى كلمة المرور'
      this.messageEn='confirmed password must be equal password'
      return false;
    }
    return true;
  }

}
