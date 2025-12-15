import { Component, OnInit } from '@angular/core';
import {ProductService} from '../../../service/Product/product.service';
import {Product} from '../../../model/product';
import {ActivatedRoute, Router} from '@angular/router';

@Component({
  selector: 'app-update',
  templateUrl: './update.component.html',
  styleUrls: ['./update.component.css']
})
export class UpdateComponent implements OnInit {

  constructor(private  productService :ProductService,private activatedRoute :ActivatedRoute,private router:Router) { }
  product: Product = new Product(); // empty product object

  ngOnInit(): void {
    this.getProductById()
  }
  getProductById(){
    let id=this.activatedRoute.snapshot.params['id']
    this.productService.getProductById(id).subscribe(result =>this.product=result);
  }
  updateProduct(){
    this.productService.update(this.product).subscribe(response =>{
      this.router.navigateByUrl('/products')
    })
  }
}
