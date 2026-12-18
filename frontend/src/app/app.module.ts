import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { ProductsComponent } from './pages/products/products.component';
import { CustomersComponent } from './pages/customers/customers.component';
import { SalesComponent } from './pages/sales/sales.component';
import { ReportsComponent } from './pages/reports/reports.component';
@NgModule({declarations:[AppComponent,DashboardComponent,ProductsComponent,CustomersComponent,SalesComponent,ReportsComponent],imports:[BrowserModule,FormsModule,HttpClientModule,AppRoutingModule],bootstrap:[AppComponent]})
export class AppModule {}