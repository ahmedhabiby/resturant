import {Component, OnInit} from '@angular/core';
import {ProductService} from '../../../service/Product/product.service';
import {Product} from '../../../model/product';
import {ActivatedRoute, Router} from '@angular/router';
import {Cart} from '../../../model/cart';
import {CartserviceService} from '../../../service/Cart/cartservice.service';

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})
export class ProductsComponent implements OnInit {
  constructor(private productService: ProductService,private activatedRoute :ActivatedRoute, private cartserviceService :CartserviceService,private router:Router) {
  }
  products: Product[]=[];
  page:number = 1;
  pageLength:number=10;
  totalItems:number;

  ngOnInit(): void {
    this.checkWhichMethod();
  }

  doSelect(event:Event){
    this.pageLength=+(<HTMLInputElement>event.target).value;
    this.checkWhichMethod();
  }

  doing(){
    this.checkWhichMethod();
  }
  getProducts(){
      this.productService.getProducts(this.page,this.pageLength).subscribe(result =>
      {
        this.products = result.products
        this.totalItems=result.totalNumberOfProducts
      });
    }
  getProductsByCategoryId(id){
    this.productService.getProductsByCategoryId(id,this.page,this.pageLength).subscribe(result =>{
      this.products = result.products
      this.totalItems=result.totalNumberOfProducts
    });
  }
  getProductsByName(name:string){

    this.productService.getProductsByName(name,this.page,this.pageLength).subscribe(result =>{
      this.products = result.products
      this.totalItems=result.totalNumberOfProducts
    });
  }
  checkWhichMethod(){
    this.activatedRoute.paramMap.subscribe(params => {
    this.loadProducts();
    });
  }
  loadProducts(){
    let isExist=this.activatedRoute.snapshot.paramMap.has('id');
    let isNameExist = this.activatedRoute.snapshot.paramMap.has('name');

    if(isNameExist){
      let name = this.activatedRoute.snapshot.paramMap.get('name');
      this.getProductsByName(name);
    }
    else{
      if (isExist) {
        let Id=this.activatedRoute.snapshot.paramMap.get('id');
        const numId=Number(Id);
        if(numId===1){
          this.getProducts();
        }
        else {
          this.getProductsByCategoryId(Id);
        }
      } else {
        this.getProducts();
      }
    }
  }
  addToCart(product:Product){
    debugger
    let item:Cart = new Cart(product);
    this.cartserviceService.addToCart(item);
  }
  getProductById(id){
    this.router.navigate(['update-product/'+id]);
  }
  deleteProduct(id){
    this.productService.deleteProduct(id).subscribe(result =>{
      this.loadProducts();
    })
  }

}
