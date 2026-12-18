import { Component } from '@angular/core';
@Component({selector:'app-root',templateUrl:'./app.component.html'})
export class AppComponent { menuOpen=false; today=new Date(); yearNow=new Date().getFullYear(); }