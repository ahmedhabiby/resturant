import { Component, OnInit } from '@angular/core';
import {ChefService} from '../../../service/Chef/chef.service';
import {Chef} from '../../../model/chef';

@Component({
  selector: 'app-chefs',
  templateUrl: './chefs.component.html',
  styleUrls: ['./chefs.component.css']
})
export class ChefsComponent implements OnInit {

  constructor(private chefService: ChefService) { }

   chefs: Chef[]=[];
    totalItems: number = 0;
  ngOnInit(): void {
    this.getChefs();
  }

  getChefs(){
    return this.chefService.getAllChefs().subscribe(response =>
    {
      this.chefs = response.chefs
      this.totalItems = response.totalNumberOfChefs
    });
  }

}
