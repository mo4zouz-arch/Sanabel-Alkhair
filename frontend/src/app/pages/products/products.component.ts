import { Component, OnInit } from '@angular/core';
import { Product } from '../../models/product.model'; import { ProductService } from '../../services/product.service';
@Component({selector:'app-products',templateUrl:'./products.component.html'})
export class ProductsComponent implements OnInit {
 products:Product[]=[]; filtered:Product[]=[]; form:Product={name:'',price:0,quantity:0}; editingId:number|null=null; search=''; loading=false; error=''; message='';
 constructor(private service:ProductService){} ngOnInit():void{this.load();}
 load():void{this.loading=true;this.service.getAll().subscribe({next:d=>{this.products=d;this.filter();this.loading=false;},error:e=>{console.error(e);this.error='تعذر تحميل المنتجات';this.loading=false;}});}
 filter():void{const q=this.search.trim().toLowerCase();this.filtered=this.products.filter(p=>p.name.toLowerCase().includes(q));}
 save():void{this.error='';this.message='';if(!this.form.name.trim()||this.form.price<=0||this.form.quantity<0){this.error='راجع الاسم والسعر والكمية.';return;}
 const req=this.editingId?this.service.update(this.editingId,this.form):this.service.create(this.form);req.subscribe({next:()=>{this.message=this.editingId?'تم تعديل المنتج بنجاح':'تمت إضافة المنتج بنجاح';this.reset();this.load();},error:e=>{console.error(e);this.error='لم يتم حفظ المنتج. راجع اتصال الباك إند.';}});}
 edit(p:Product):void{this.editingId=p.id||null;this.form={name:p.name,price:p.price,quantity:p.quantity};window.scrollTo({top:0,behavior:'smooth'});}
 remove(p:Product):void{if(!p.id||!confirm('هل أنت متأكد من حذف المنتج: '+p.name+'؟'))return;this.service.delete(p.id).subscribe({next:()=>{this.message='تم حذف المنتج';this.load();},error:e=>{console.error(e);this.error='تعذر حذف المنتج؛ قد يكون مرتبطًا بعملية بيع.';}});}
 reset():void{this.form={name:'',price:0,quantity:0};this.editingId=null;}
}