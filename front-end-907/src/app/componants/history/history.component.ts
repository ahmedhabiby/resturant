import { Component, OnInit } from '@angular/core';
import {HistoryService} from '../../../service/History/history.service';
import {History} from '../../../model/history';

@Component({
  selector: 'app-history',
  templateUrl: './history.component.html',
  styleUrls: ['./history.component.css']
})
export class HistoryComponent implements OnInit {
  history :History[]=[];
  page : number = 1;
  size : number=60;

  constructor(private historyService :HistoryService) { }

  ngOnInit(): void {
    this.getOrders()
  }
  search(dateFrom,dateTo){
    this.historyService.getOrdersFromDateToDate(dateFrom,dateTo,this.page,this.size).subscribe(response => this.history  = response);
  }
  getOrders(){
    this.historyService.getOrdersByUserId(this.page,this.size).subscribe(response => this.history  = response);
  }
  doSort(cd,acs,ud,desc){
    if(acs&&cd){
      this.historyService.SortAscendingBasedOnCreatedAt(this.page,this.size).subscribe(response => this.history  = response);
    }
    if(acs&&ud){
      this.historyService.SortAscendingBasedOnUpdatedAt(this.page,this.size).subscribe(response => this.history  = response);
    }
    if(desc&&cd){
      this.historyService.SortDescendingBasedOnCreatedAt(this.page,this.size).subscribe(response => this.history  = response);
    }
    if(desc&&ud){
      this.historyService.SortDescendingBasedOnUpdatedAt(this.page,this.size).subscribe(response => this.history  = response);
    }

  }

}
