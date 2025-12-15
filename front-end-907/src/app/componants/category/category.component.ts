import {Component, OnInit} from '@angular/core';
import {CategoryService} from '../../../service/Category/category.service';
import {Category} from '../../../model/category';
import {AuthService} from '../../../service/security/auth.service';

@Component({
  selector: 'app-category',
  templateUrl: './category.component.html',
  styleUrls: ['./category.component.css']
})
export class CategoryComponent implements OnInit {
  constructor(private categoryService: CategoryService,private authService :AuthService) { }


  category: Category[]=[];

  ngOnInit(): void {
  this.getCategories()
  }


  getCategories() {
   return  this.categoryService.getCategories().subscribe(
     result=>{
       this.category=result.categories
     }
   )
  }
  isUserLogin():boolean{
    return this.authService.isUserLogin();
  }


}
