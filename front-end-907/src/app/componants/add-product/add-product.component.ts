import { Component, OnInit } from '@angular/core';
import {Product} from '../../../model/product';
import {ProductService} from '../../../service/Product/product.service';
import {dashCaseToCamelCase} from '@angular/compiler/src/util';
import {Router} from '@angular/router';

@Component({
  selector: 'app-add-product',
  templateUrl: './add-product.component.html',
  styleUrls: ['./add-product.component.css']
})
export class AddProductComponent implements OnInit {

  constructor(private productService: ProductService,private router :Router) { }
   product: Product=new Product();

  ngOnInit(): void {
  }
  addProduct() {
    this.productService.addProduct(this.product).subscribe(
      response => {
        this.router.navigateByUrl('/products');
      }
    )
  }

}
