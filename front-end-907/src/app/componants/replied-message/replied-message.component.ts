import { Component, OnInit } from '@angular/core';
import {Contact} from '../../../model/contact';
import {ContactService} from '../../../service/Contact/contact.service';
import {ActivatedRoute, Router} from '@angular/router';

@Component({
  selector: 'app-replied-message',
  templateUrl: './replied-message.component.html',
  styleUrls: ['./replied-message.component.css']
})
export class RepliedMessageComponent implements OnInit {

  constructor(private contactService :ContactService,private activatedRoute :ActivatedRoute,private router:Router) { }
 message:string=""
  messageEn:string=""
  messageAr:string=""
  ngOnInit(): void {
  }
 doRepliedMessage(){
    debugger
    if(!this.isValidate()){
      setTimeout(() => {
        this.messageAr = "";
        this.messageEn = "";
      }, 3000);
      return;
    }
    let id=this.activatedRoute.snapshot.params['id'];
    this.contactService.doRepliedMessage(id, this.message).subscribe(response =>{
      alert("success");
    })
   this.router.navigate(['/all-contact']);
 }
 isValidate():boolean{
    debugger
    if(!this.message){
      this.messageAr="لا يمكن ترك الرساله فارغه"
      this.messageEn="message cannot be Empty"
      return false;
    }
    return true;
 }
}
