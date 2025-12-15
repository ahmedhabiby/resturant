import {Component, OnInit} from '@angular/core';
import {AuthService} from '../../../service/security/auth.service';
import {CartserviceService} from '../../../service/Cart/cartservice.service';

@Component({
  selector: 'app-card',
  templateUrl: './card.component.html',
  styleUrls: ['./card.component.css']
})

export class CardComponent implements OnInit {
  totalSize = 0;
  totalPrice = 0;
  constructor(private authService :AuthService,private cartserviceService :CartserviceService) {
  }

  ngOnInit(): void {
    this.cartserviceService.totalPrice.subscribe(
      totalPrice => this.totalPrice = totalPrice
    )
    this.cartserviceService.totalSize.subscribe(
      totalSize => this.totalSize = totalSize
    )
    }

  isUserLogin():boolean{
    return this.authService.isUserLogin();
  }
}
