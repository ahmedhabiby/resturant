import { Component, OnInit } from '@angular/core';
import {UserDetailsService} from '../../../service/User-Details/user-details.service';
import {UserDetails} from '../../../model/user-details';
import {Observable} from 'rxjs';
import {Router} from '@angular/router';

@Component({
  selector: 'app-user-details',
  templateUrl: './user-details.component.html',
  styleUrls: ['./user-details.component.css']
})
export class UserDetailsComponent implements OnInit {
  constructor(private userDetailsService :UserDetailsService,private router: Router) { }

  userDetails:UserDetails=new UserDetails();
  messageAr:string=""
  messageEn:string=""

  ngOnInit(): void {
  }
  saveUserDetails() {
    if (!this.isValidatedInputs(this.userDetails.age,this.userDetails.phoneNumber,this.userDetails.address)) {
      setTimeout(() => {
        this.messageAr = "";
        this.messageEn = "";
      }, 3000);
      return;
    }
      this.userDetailsService.saveUserDetails(this.userDetails).subscribe(
        response =>
          response
      )
 this.router.navigateByUrl('cardDetails')
  }
    isValidatedInputs(age,phoneNumber,address):boolean{

      if (!address){
        this.messageAr='لا يجب ترك العنوان فارغا'
        this.messageEn='Address must be not empty'
        return false;
      }
      if(!phoneNumber){
        this.messageAr='لا يجب ترك الرقم فارغا'
        this.messageEn='Phone Number must be not empty'
        return false;
      }


      if(!age){
        this.messageAr='لا يجب ترك العمر فارغا'
        this.messageEn='Age must be not empty'
        return false;
      }
      return true;

    }


}
