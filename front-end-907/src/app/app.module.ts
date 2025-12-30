import {RouterModule, Routes} from '@angular/router';
import {AppComponent} from './app.component';
import {NgModule} from '@angular/core';
import {ProductsComponent} from './componants/products/products.component';
import {HeaderComponent} from './componants/header/header.component';
import {CategoryComponent} from './componants/category/category.component';
import {CardDetailsComponent} from './componants/card-details/card-details.component';
import {CardComponent} from './componants/card/card.component';
import {BrowserModule} from '@angular/platform-browser';
import {FooterComponent} from './componants/footer/footer.component';
import { ChefsComponent } from './componants/chefs/chefs.component';
import { ContactInfoComponent } from './componants/contact-info/contact-info.component';
import {APP_BASE_HREF} from '@angular/common';
import {HTTP_INTERCEPTORS, HttpClientModule} from '@angular/common/http';
import { LoginComponent } from './componants/login/login.component';
import { SignupComponent } from './componants/signup/signup.component';
import {AuthGuard} from '../service/guard/auth.guard';
import {NotAuthGuard} from '../service/guard/not-auth.guard';
import {AuthInterceptor} from '../service/interceptor/auth.interceptor';
import {NgbPaginationModule} from '@ng-bootstrap/ng-bootstrap';
import { ResultComponent } from './componants/Order-Res/result/result.component';
import {UpdateComponent} from './componants/update/update.component';
import {FormsModule} from '@angular/forms';
import { AddProductComponent } from './componants/add-product/add-product.component';
import { AllContactComponent } from './componants/all-contact/all-contact.component';
import { MyContactComponent } from './componants/my-contact/my-contact.component';
import { RepliedMessageComponent } from './componants/replied-message/replied-message.component';
import { UserDetailsComponent } from './componants/user-details/user-details.component';
import { HistoryComponent } from './componants/history/history.component';

// http://localhost:4200/
export const routes: Routes = [

  // http://localhost:4200/active
  {path: 'products', component: ProductsComponent, canActivate: [AuthGuard]},
  {path: 'cardDetails', component: CardDetailsComponent,canActivate: [AuthGuard]},
  {path: 'contact-info', component: ContactInfoComponent,canActivate: [AuthGuard]},
  {path: 'chefs', component: ChefsComponent,canActivate: [AuthGuard]},
  {path: 'category/:id', component: ProductsComponent, canActivate: [AuthGuard]},
  {path: 'product/:name', component: ProductsComponent, canActivate: [AuthGuard]},
  {path: 'login', component: LoginComponent, canActivate: [NotAuthGuard]},
  {path: 'signup', component: SignupComponent, canActivate: [NotAuthGuard]},
  {path: 'result/code/:code/size/:size/price/:price', component:ResultComponent, canActivate: [AuthGuard]},
  { path: 'update-product/:id', component: UpdateComponent, canActivate: [AuthGuard] },
  { path: 'add-product', component: AddProductComponent, canActivate: [AuthGuard] },
  { path: 'all-contact', component: AllContactComponent, canActivate: [AuthGuard] },
  { path: 'my-contact', component: MyContactComponent, canActivate: [AuthGuard] },
  { path: 'replied/:id', component: RepliedMessageComponent, canActivate: [AuthGuard] },
  { path: 'userDetails', component: UserDetailsComponent, canActivate: [AuthGuard] },
  { path: 'history', component: HistoryComponent, canActivate: [AuthGuard] },







  // http://localhost:4200/
  {path: '', redirectTo: '/products', pathMatch: 'full'},

  // if user enter thing without all routes
  {path: '**', redirectTo: '/products', pathMatch: 'full'}

];

/*
*   // http://localhost:4200/
  {path: '', component:OrderItemsComponent}
* */
@NgModule({
  declarations: [
    AppComponent,
    ProductsComponent,
    HeaderComponent,
    CategoryComponent,
    CardDetailsComponent,
    CardComponent,
    FooterComponent,
    ChefsComponent,
    ContactInfoComponent,
    LoginComponent,
    SignupComponent,
    ResultComponent,
    UpdateComponent,
    AddProductComponent,
    AllContactComponent,
    MyContactComponent,
    RepliedMessageComponent,
    UserDetailsComponent,
    HistoryComponent,
  ],
  imports: [
    RouterModule.forRoot(routes),
    BrowserModule,
    HttpClientModule,
    NgbPaginationModule,
    FormsModule,
  ],
  providers: [{ provide: APP_BASE_HREF, useValue: '/' },
    {
      provide: HTTP_INTERCEPTORS,
      useClass: AuthInterceptor,
      multi: true
    }],
  bootstrap: [
    AppComponent
  ]
})
export class AppModule { }
