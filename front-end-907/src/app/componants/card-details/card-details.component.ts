import {Component, OnInit} from '@angular/core';
import {CartserviceService} from '../../../service/Cart/cartservice.service';
import {Cart} from '../../../model/cart';
import {OrderService} from '../../../service/Order/order.service';
import {Router} from '@angular/router';

@Component({
  selector: 'app-card-details',
  templateUrl: './card-details.component.html',
  styleUrls: ['./card-details.component.css']
})
export class CardDetailsComponent implements OnInit {
  constructor(private cartserviceService :CartserviceService,private orderService :OrderService,private router:Router) {
  }
  items:Cart[]=[];
    ngOnInit(): void {
      this.items=this.cartserviceService.items
    }

    addProduct(item:Cart){
      this.cartserviceService.addToCart(item);
    }
    removeProduct(item:Cart){
      this.cartserviceService.removeItem(item);
    }
    clearItems(item:Cart){
      this.cartserviceService.clearItems(item);
    }
    addOrder(){
       const items=this.cartserviceService.items.map(order=>({
        id:order.id,
        quantity:order.quantity
      }));
    this.orderService.createOrder(items).subscribe(
      response =>{
        this.router.navigateByUrl("result/code/" + response.code + "/size/" + response.totalNumber+ "/price/"+ + response.totalPrice)
        this.cartserviceService.items = [];
        this.cartserviceService.totalPrice.next(0);
        this.cartserviceService.totalSize.next(0);
        });
    }
}
