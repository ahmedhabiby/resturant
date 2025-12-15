import { Component, OnInit } from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';

@Component({
  selector: 'app-result',
  templateUrl: './result.component.html',
  styleUrls: ['./result.component.css']
})
export class ResultComponent implements OnInit {
  code: string;
  totalPrice: string;
  totalNumber: string;

  constructor(private activatedRoute: ActivatedRoute, private router: Router) { }

  ngOnInit(): void {

    let isCodeExist = this.activatedRoute.snapshot.paramMap.has('code');
    let isSizeExist = this.activatedRoute.snapshot.paramMap.has('size');
    let isPriceExist = this.activatedRoute.snapshot.paramMap.has('price');

    if (!isCodeExist && !isSizeExist && !isPriceExist) {
      this.router.navigateByUrl("/product");
    }

    this.code = this.activatedRoute.snapshot.paramMap.get('code');
    this.totalPrice = this.activatedRoute.snapshot.paramMap.get('size');
    this.totalNumber = this.activatedRoute.snapshot.paramMap.get('price');
  }
}
