import { Customer } from './customer.model';
import { Product } from './product.model';
export interface Sale { id?:number; saleDate:string; totalPrice:number; customer?:Customer; saleItems?:SaleItem[]; }
export interface SaleItem { id?:number; quantity:number; price:number; product?:Product; }
