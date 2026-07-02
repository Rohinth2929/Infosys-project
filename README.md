# Coffee Management System

A professional coffee shop management system built for Infosys Springboard internship project.

## 🌟 Project Overview

The Coffee Management System is a full-stack web application designed to streamline coffee shop operations. It provides role-based access for admins, customers, waiters, and chefs with real-time order tracking and analytics.

## 🏗️ Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.1.5
- **Architecture**: MVC Layered (Controller → Service → Repository → Entity)
- **Security**: Spring Security with JWT Authentication
- **Database**: MySQL

### Frontend
- **HTML5, CSS3, Bootstrap 5**
- **JavaScript** with Chart.js for visualizations
- **Responsive Design**

## 📁 Project Structure

```
coffee-management-system/
├── coffee-management-system/     # Spring Boot Backend
│   ├── src/main/java/com/coffeeshop/
│   │   ├── controller/          # REST Controllers
│   │   ├── service/            # Business Logic
│   │   ├── repository/        # Data Access
│   │   ├── entity/             # JPA Entities
│   │   ├── dto/                # Data Transfer Objects
│   │   ├── security/           # JWT & Security
│   │   └── exception/          # Exception Handling
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── webapp/                       # Frontend
│   ├── css/style.css           # Main Stylesheet
│   ├── js/app.js              # JavaScript Functions
│   ├── index.html             # Landing Page
│   ├── login.html             # Login Page
│   ├── register.html          # Registration Page
│   ├── admin-dashboard.html   # Admin Dashboard
│   ├── customer-dashboard.html # Customer Dashboard
│   ├── waiter-dashboard.html  # Waiter Dashboard
│   ├── chef-dashboard.html    # Chef Dashboard
│   ├── menu.html              # Menu & Ordering
│   ├── tables.html            # Table Booking
│   └── orders.html            # Order Tracking
├── database/
│   └── schema.sql             # MySQL Database Schema
└── README.md
```

## 🔑 User Roles

| Role | Description |
|------|-------------|
| **Admin** | Full system access, analytics, user & menu management |
| **Customer** | Browse menu, place orders, book tables, view history |
| **Waiter** | View orders, update delivery status |
| **Chef** | View kitchen orders, update preparation status |

## 🚀 Getting Started

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven 3.8+

### Database Setup
1. Create a MySQL database:
```sql
CREATE DATABASE coffee_shop_db;
```

2. Update `application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/coffee_shop_db
spring.datasource.username=root
spring.datasource.password=your_password
```

3. The application will automatically create tables on startup.

### Running the Backend
```bash
cd coffee-management-system
mvn spring-boot:run
```

The backend will start at `http://localhost:8080`

### Running the Frontend
Simply open `webapp/index.html` in a web browser, or use a local server:
```bash
# Using Python
cd webapp
python -m http.server 8000
```

## 📝 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Menu
- `GET /api/menu` - Get all menu items
- `GET /api/menu/available` - Get available items
- `POST /api/menu/add` - Add menu item (Admin)
- `PUT /api/menu/update/{id}` - Update item (Admin)

### Orders
- `POST /api/orders` - Create new order
- `GET /api/orders` - Get all orders
- `GET /api/orders/user/{id}` - Get user orders
- `PUT /api/orders/{id}/status` - Update order status

### Bookings
- `POST /api/bookings` - Create booking
- `GET /api/bookings/user/{id}` - Get user bookings
- `GET /api/bookings/tables/available` - Get available tables

### Analytics (Admin)
- `GET /api/analytics/summary` - Dashboard summary
- `GET /api/analytics/orders-per-day` - Orders chart data
- `GET /api/analytics/revenue` - Revenue data
- `GET /api/analytics/category-distribution` - Category breakdown

## 💡 Key Features

- ✅ JWT-based Authentication
- ✅ Role-based Access Control (RBAC)
- ✅ Real-time Order Tracking
- ✅ Table Booking System
- ✅ Menu Management
- ✅ Admin Analytics Dashboard with Charts
- ✅ Kitchen Management System
- ✅ Responsive Design

## 📸 Screenshots

The application includes:
- Professional landing page with hero section
- Login/Registration with demo accounts
- Admin dashboard with Chart.js visualizations
- Customer dashboard with orders & bookings
- Waiter dashboard for order delivery
- Chef dashboard for kitchen management
- Interactive menu with cart
- Table booking system

## 🔐 Demo Accounts

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@coffee.com | Password123! |
| Customer | john@customer.com | Password123! |
| Waiter | mike@waiter.com | Password123! |
| Chef | gordon@chef.com | Password123! |

## 🛠️ Technologies Used

### Backend
- Java 17
- Spring Boot 3.1.5
- Spring Security
- Spring Data JPA
- MySQL
- JWT (jjwt)
- Lombok

### Frontend
- HTML5
- CSS3
- Bootstrap 5
- JavaScript (ES6+)
- Chart.js
- Font Awesome 6

## 📅 Week-wise Implementation Plan

### Week 1-2: User Authentication & Profile
- User registration and login
- JWT token implementation
- Role-based access control
- Profile management

### Week 3-4: Table Booking and Menu
- Menu browsing and display
- Table booking system
- Cart functionality
- Order placement

### Week 5-6: Kitchen Management
- Chef dashboard
- Order preparation workflow
- Status updates

### Week 7: Admin Panel
- Menu CRUD operations
- User management
- Analytics dashboard

### Week 8: Final Features
- Dashboard charts
- Order history
- Testing and documentation

## 📄 Documentation

See `PROJECT_EXPLANATION.md` for detailed project documentation including:
- Problem Statement
- Business Value
- Database Design (ER Diagram)
- API Documentation
- Implementation Guide

## 🎯 Future Scope

- Mobile application (Android/iOS)
- Payment gateway integration
- SMS/Email notifications
- Inventory management
- Staff scheduling
- Customer loyalty program
- Multi-branch support
- AI-based recommendations

## 📝 License

This project is created for educational purposes as part of the Infosys Springboard internship program.

---

**Built with ❤️ for Infosys Springboard**

