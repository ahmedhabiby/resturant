import { Component, OnInit } from '@angular/core';
import {Contact} from '../../../model/contact';
import {ContactService} from '../../../service/Contact/contact.service';

@Component({
  selector: 'app-my-contact',
  templateUrl: './my-contact.component.html',
  styleUrls: ['./my-contact.component.css']
})
export class MyContactComponent implements OnInit {

  constructor(private contactService :ContactService) { }

  contacts:Contact[]=[];

  ngOnInit(): void {
    this.getContactForLoginUser()
  }
  getContactForLoginUser(){
    this.contactService.getContactForLoginUser().subscribe(
      result=>this.contacts = result
    )
  }
}
