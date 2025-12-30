import {Component, OnInit} from '@angular/core';
import {CartserviceService} from '../../../service/Cart/cartservice.service';
import {Cart} from '../../../model/cart';
import {OrderService} from '../../../service/Order/order.service';
import {Router} from '@angular/router';
import {UserDetails} from '../../../model/user-details';
import {UserDetailsService} from '../../../service/User-Details/user-details.service';

@Component({
  selector: 'app-card-details',
  templateUrl: './card-details.component.html',
  styleUrls: ['./card-details.component.css']
})
export class CardDetailsComponent implements OnInit {
  constructor(private cartserviceService :CartserviceService,private userDetailsService :UserDetailsService,private orderService :OrderService,private router:Router) {
  }
  userDetails:UserDetails[]=[];
  items:Cart[]=[];
    ngOnInit(): void {
      this.items=this.cartserviceService.items
      this.getUserDetails()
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
      if (!this.userDetails){
        alert("Please full your details first!")
        this.router.navigateByUrl('userDetails')
        return
      }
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
  getUserDetails(){
    this.userDetailsService.getUserDetils().subscribe(response =>{
      this.userDetails = response;
    })
  }
}
