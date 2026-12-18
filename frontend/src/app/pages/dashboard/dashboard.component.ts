import { Component, OnInit } from '@angular/core';
import { DashboardService } from '../../services/dashboard.service';
@Component({selector:'app-dashboard',templateUrl:'./dashboard.component.html'})
export class DashboardComponent implements OnInit {
 data:any={productsCount:0,customersCount:0,salesCount:0}; loading=true; error=''; today=new Date();
 constructor(private dashboardService:DashboardService){}
 ngOnInit():void{this.dashboardService.getDashboard().subscribe({next:d=>{this.data=d;this.loading=false;},error:e=>{console.error(e);this.error='تعذر تحميل بيانات لوحة التحكم. تأكد أن الباك إند يعمل.';this.loading=false;}});}
 get totalSales():number|null{return this.data.totalSales == null ? null : Number(this.data.totalSales);}
}