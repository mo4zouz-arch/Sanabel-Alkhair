# واجهة سنابل الخير — Angular 14

## المتطلبات
- Node.js 16.20.x (متوافق مع Angular 14)
- npm
- تشغيل Spring Boot على `http://localhost:8080`
- تشغيل MySQL والباك إند أولًا

## التشغيل
افتح Terminal داخل مجلد `frontend` ثم نفّذ:

```bash
npm install
npm start
```

افتح `http://localhost:4200`.

## الصفحات
- لوحة التحكم: `GET /api/dashboard`
- المنتجات: `GET/POST /api/products` و `PUT/DELETE /api/products/{id}`
- العملاء: `GET/POST /api/customers` و `PUT/DELETE /api/customers/{id}` وسجل المشتريات `GET /api/customers/{id}/history`
- المبيعات والفواتير: قراءة القائمة والتفاصيل عبر `GET /api/sales` و `GET /api/sales/{id}`
- التقارير: `/api/reports/daily` و `/monthly` و `/total`

## ملاحظات مهمة عن مطابقة الباك إند
1. لم أغيّر ملفات الباك إند.
2. `SaleController` الموجود في المشروع يوفّر GET فقط، ولا يحتوي POST لإنشاء عملية بيع؛ لذلك صفحة المبيعات للعرض والتفاصيل فقط، ولا تعرض زر حفظ بيع غير عامل.
3. `DashboardServiceImpl` الحالي يرجع `productsCount` و`customersCount` و`salesCount` فقط، ولا يرجع `totalSales` أو `lowStockCount`. الواجهة تعرض إجمالي المبيعات كصفر ما لم يضف الباك إند هذا الحقل.
4. يوجد `spring-boot-starter-security` في `pom.xml` المرفق. إذا ظهرت استجابة 401/403 للطلبات، فالمشكلة من إعدادات Security في الباك إند وليست من Angular. لم أضف شاشة Login لأنك طلبت عدم تغيير الباك إند ولم تقدّم API تسجيل دخول.
5. الخطوط تستخدم Google Fonts إن توفر الإنترنت، لكن الواجهة نفسها تعمل محليًا بدونها باستخدام خطوط النظام.
