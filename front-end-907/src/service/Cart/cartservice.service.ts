import { Injectable } from '@angular/core';
import {Cart} from '../../model/cart';
import {BehaviorSubject, Subject} from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CartserviceService {

  items:Cart[] = [];
  totalSize:Subject<number>=new BehaviorSubject(0);
  totalPrice:Subject<number>=new BehaviorSubject(0);
  constructor() { }

  addToCart(newitem:Cart){
    debugger;
    let isExsist=false;
    let itemExist=undefined;
    if(this.items.length>0){
          itemExist =this.items.find(item=>item.id===newitem.id)
    }
    isExsist=(itemExist!==undefined);
    if(isExsist){
      itemExist.quantity++;
    }
    else {
      this.items.push(newitem);
    }
    this.calculateTotals()
  }

  calculateTotals(){
    let totalelements=0;
    let totalprice=0;
    for(let item of this.items){
      totalelements+=item.quantity;
      totalprice+=item.quantity*item.price;
    }
    this.totalPrice.next(totalprice);
    this.totalSize.next(totalelements);
  }
  removeItem(item:Cart){
    if(item.quantity>1){
      item.quantity--;
    }
    else {
      this.items.splice(this.items.indexOf(item),1);
    }
    this.calculateTotals();
  }
  clearItems(item:Cart){
    this.items.splice(this.items.indexOf(item),1);
    this.calculateTotals();
  }
  c
}
