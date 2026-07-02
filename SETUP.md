te_path>c:/rohith coffee/SETUP.md</absolute_path>
<parameter name="content"># Coffee Management System - Setup Instructions

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Database Setup

### Step 1: Create Database
Open MySQL and run:
```sql
CREATE DATABASE coffee_shop_db;
```

### Step 2: Import Schema
Run the SQL schema file:
```bash
mysql -u root -p coffee_shop_db < database/schema.sql
```

Or import via MySQL Workbench - File > Open SQL Script > select `database/schema.sql`

## Backend Setup

### Step 1: Configure Database Credentials
Edit `coffee-management-system/src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Step 2: Start Backend
```bash
cd coffee-management-system
mvn spring-boot:run
```

Wait for: `Started CoffeeShopApplication in X seconds`

## Frontend Setup

### Option 1: Open Directly
Simply open in browser:
```
webapp/index.html
```

### Option 2: Use HTTP Server
```bash
cd webapp
python -m http.server 8081
```
Then open: http://localhost:8081

## Test Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@coffee.com | Password123! |
| Customer | john@customer.com | Password123! |
| Waiter | mike@waiter.com | Password123! |
| Chef | gordon@chef.com | Password123! |

## API Endpoints

### Authentication
- POST /api/auth/register
- POST /api/auth/login
- GET /api/auth/current

### Menu (Public)
- GET /api/menu
- GET /api/menu/available

### Menu (Admin)
- POST /api/menu
- PUT /api/menu/{id}
- DELETE /api/menu/{id}

### Orders
- POST /api/orders
- GET /api/orders
- PUT /api/orders/{id}/status

### Tables
- GET /api/tables
- POST /api/bookings

### Analytics (Admin)
- GET /api/analytics/summary
- GET /api/analytics/orders-per-day
- GET /api/analytics/revenue

## Troubleshooting

### Connection Refused
- Check MySQL is running
- Verify username/password in application.properties

### 401 Unauthorized
- Use correct login credentials
- Check JWT token is being sent

### CORS Error
- Backend must be running
- Check port 8080 is not blocked
