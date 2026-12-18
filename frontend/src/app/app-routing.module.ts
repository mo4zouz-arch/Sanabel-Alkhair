import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { ProductsComponent } from './pages/products/products.component';
import { CustomersComponent } from './pages/customers/customers.component';
import { SalesComponent } from './pages/sales/sales.component';
import { ReportsComponent } from './pages/reports/reports.component';
const routes: Routes = [
 {path:'',redirectTo:'dashboard',pathMatch:'full'}, {path:'dashboard',component:DashboardComponent},
 {path:'products',component:ProductsComponent},{path:'customers',component:CustomersComponent},
 {path:'sales',component:SalesComponent},{path:'reports',component:ReportsComponent},{path:'**',redirectTo:'dashboard'}
];
@NgModule({imports:[RouterModule.forRoot(routes)],exports:[RouterModule]}) export class AppRoutingModule {}