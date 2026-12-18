import { Component, OnInit } from '@angular/core'; import { Customer } from '../../models/customer.model'; import { CustomerService } from '../../services/customer.service';
@Component({selector:'app-customers',templateUrl:'./customers.component.html'})
export class CustomersComponent implements OnInit {
 customers:Customer[]=[]; filtered:Customer[]=[]; form:Customer={name:'',phone:''}; editingId:number|null=null; search=''; error=''; message=''; history:any[]=[]; historyCustomer='';
 constructor(private service:CustomerService){} ngOnInit():void{this.load();}
 load():void{this.service.getAll().subscribe({next:d=>{this.customers=d;this.filter();},error:e=>{console.error(e);this.error='تعذر تحميل العملاء.';}});}
 filter():void{const q=this.search.trim().toLowerCase();this.filtered=this.customers.filter(c=>(c.name||'').toLowerCase().includes(q)||(c.phone||'').includes(q));}
 save():void{this.error='';if(!this.form.name.trim()){this.error='اكتب اسم العميل.';return;}const req=this.editingId?this.service.update(this.editingId,this.form):this.service.create(this.form);req.subscribe({next:()=>{this.message=this.editingId?'تم تعديل بيانات العميل':'تم تسجيل العميل';this.reset();this.load();},error:e=>{console.error(e);this.error='تعذر حفظ بيانات العميل.';}});}
 edit(c:Customer):void{this.editingId=c.id||null;this.form={name:c.name,phone:c.phone||''};window.scrollTo({top:0,behavior:'smooth'});}
 remove(c:Customer):void{if(!c.id||!confirm('حذف العميل '+c.name+'؟'))return;this.service.delete(c.id).subscribe({next:()=>{this.message='تم حذف العميل';this.load();},error:e=>{console.error(e);this.error='تعذر الحذف؛ قد يكون للعميل مبيعات مسجلة.';}});}
 showHistory(c:Customer):void{if(!c.id)return;this.historyCustomer=c.name;this.service.history(c.id).subscribe({next:d=>this.history=d,error:e=>{console.error(e);this.error='تعذر تحميل سجل مشتريات العميل.';}});}
 reset():void{this.form={name:'',phone:''};this.editingId=null;}
}