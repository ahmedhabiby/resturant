import { Component, OnInit } from '@angular/core';
import {ContactService} from '../../../service/Contact/contact.service';
import {map} from 'rxjs/operators';
import {Contact} from '../../../model/contact';

@Component({
  selector: 'app-contact-info',
  templateUrl: './contact-info.component.html',
  styleUrls: ['./contact-info.component.css']
})
export class ContactInfoComponent implements OnInit {
  messageAr:string=""
  messageEn:string=""
  isSuccess: boolean = false;
 contact:Contact = new Contact();
  constructor(private contactService :ContactService) { }

  ngOnInit(): void {
  }
  doContact() {
    if(!this.isValidatedInputs(this.contact.name,this.contact.email,this.contact.subject,this.contact.message)){
      setTimeout(() => {
        this.messageAr = "";
        this.messageEn = "";
      }, 3000);
      return;
    }
    this.contactService.doContact(this.contact).subscribe({
      next: (response) => {
        this.isSuccess = true;
        this.messageEn = "Message sent successfully!";
        this.messageAr = "تم إرسال الرسالة بنجاح";

        // Clear the form
        this.contact = new Contact();

        // Remove message after 3 seconds
        setTimeout(() => {
          this.messageEn = "";
          this.messageAr = "";
        }, 3000);
      },
      error: (err) => {
        this.isSuccess = false;
        this.messageEn = "Failed to send message.";
        this.messageAr = "فشل إرسال الرسالة";
        console.error(err);
      }
    });
  }
  isValidatedInputs(name,email,subject,message):boolean{
    if(!name){
      this.messageAr='لا يجب ترك الاسم فارغا'
      this.messageEn='name must be not empty'
      return false;
    }
    if(!email){
      this.messageAr='لا يجب ترك الايميل فارغا'
      this.messageEn='email must be not empty'
      return false;
    }
    if (!subject){
      this.messageAr='لا يجب ترك الموضوع فارغا'
      this.messageEn='subject must be not empty'
      return false;
    }
    if(!message){
      this.messageAr='لا يجب ترك الرسالة فارغا'
      this.messageEn='message must be not empty'
      return false;
    }
    return true;

  }

}
