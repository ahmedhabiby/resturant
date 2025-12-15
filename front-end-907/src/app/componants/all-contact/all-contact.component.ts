import { Component, OnInit } from '@angular/core';
import {ContactService} from '../../../service/Contact/contact.service';
import {Contact} from '../../../model/contact';
import {Router} from '@angular/router';

@Component({
  selector: 'app-all-contact',
  templateUrl: './all-contact.component.html',
  styleUrls: ['./all-contact.component.css']
})
export class AllContactComponent implements OnInit {

  constructor(private contactService :ContactService ,private router:Router) { }

  contacts:Contact[]=[];

  ngOnInit(): void {
    this.getAllContact()
  }
  getAllContact(){
    this.contactService.getAllContact().subscribe(
      result=>this.contacts = result
    )
  }
  openReplied(id){
    debugger
    this.router.navigate(['replied/'+id]);
  }

}
