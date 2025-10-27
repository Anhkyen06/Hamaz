# 🧪 Test Accounts - Hamaz E-commerce

## 👤 **Tài khoản Test**

### **1. Admin Account**
- **Username**: `admin`
- **Password**: `admin123`
- **Email**: `admin@hamaz.vn`
- **Role**: ADMIN
- **Quyền**: Quản lý toàn bộ hệ thống

### **2. Customer Account**
- **Username**: `customer`
- **Password**: `customer123`
- **Email**: `customer@hamaz.vn`
- **Role**: CUSTOMER
- **Quyền**: Mua sắm, đặt hàng, đánh giá

### **3. Seller Account**
- **Username**: `seller`
- **Password**: `seller123`
- **Email**: `seller@hamaz.vn`
- **Role**: SELLER
- **Quyền**: Quản lý sản phẩm, đơn hàng

### **4. Test User**
- **Username**: `testuser`
- **Password**: `test123`
- **Email**: `test@hamaz.vn`
- **Role**: CUSTOMER
- **Quyền**: Mua sắm, đặt hàng

## 🛒 **Test Data**

### **Sản phẩm mẫu:**
1. **iPhone 15 Pro Max** - 29,990,000₫
2. **Samsung Galaxy S24 Ultra** - 24,990,000₫
3. **MacBook Pro M3** - 45,990,000₫
4. **Dell XPS 13** - 32,990,000₫

### **Danh mục:**
- Điện thoại
- Laptop
- Thời trang
- Gia dụng

## 🔐 **Login Instructions**

1. **Truy cập**: `http://localhost:3000/login`
2. **Nhập thông tin** từ bảng trên
3. **Click "Đăng nhập"**
4. **Bắt đầu mua sắm!**

## 🎯 **Test Scenarios**

### **Scenario 1: Mua sắm cơ bản**
1. Login với `customer` / `customer123`
2. Browse sản phẩm
3. Thêm vào giỏ hàng
4. Checkout
5. Xem đơn hàng

### **Scenario 2: Admin quản lý**
1. Login với `admin` / `admin123`
2. Truy cập Admin Dashboard
3. Quản lý sản phẩm
4. Xem báo cáo

### **Scenario 3: Seller bán hàng**
1. Login với `seller` / `seller123`
2. Thêm sản phẩm mới
3. Quản lý đơn hàng
4. Cập nhật thông tin

## 🚀 **Quick Start**

```bash
# 1. Start Backend
cd ecommerce
mvn spring-boot:run

# 2. Start Frontend
cd frontend
npm start

# 3. Open browser
http://localhost:3000
```

## 📱 **Mobile Testing**

- **Responsive Design**: Test trên mobile
- **Touch Gestures**: Swipe, tap, pinch
- **Performance**: Load time, smooth scrolling

## 🔍 **API Testing**

### **Authentication**
```bash
# Login
POST http://localhost:8080/api/auth/login
{
  "username": "customer",
  "password": "customer123"
}
```

### **Products**
```bash
# Get all products
GET http://localhost:8080/api/products

# Get product by ID
GET http://localhost:8080/api/products/1
```

### **Cart**
```bash
# Add to cart
POST http://localhost:8080/api/cart/add
{
  "productId": 1,
  "quantity": 2
}
```

## 🎉 **Happy Testing!**

Tất cả tài khoản đã được tạo sẵn trong database. Bạn có thể sử dụng ngay để test các tính năng!










