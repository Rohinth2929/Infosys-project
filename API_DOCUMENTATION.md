g# Coffee Management System - API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication Endpoints

### POST /auth/register
Register a new user.

**Request:**
```json
{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": "1234567890",
    "role": "CUSTOMER"
}
```

**Response:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "CUSTOMER"
}
```

### POST /auth/login
Login with existing credentials.

**Request:**
```json
{
    "email": "admin@coffee.com",
    "password": "Password123!"
}
```

**Response:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "userId": 1,
    "name": "Admin User",
    "email": "admin@coffee.com",
    "role": "ADMIN"
}
```

---

## Menu Endpoints

### GET /menu
Get all menu items.

**Response:**
```json
[
    {
        "itemId": 1,
        "name": "Espresso",
        "category": "COFFEE",
        "price": 120.00,
        "description": "Strong and bold single shot",
        "isAvailable": true
    }
]
```

### GET /menu/available
Get only available menu items.

### GET /menu/category/{category}
Get menu items by category.
- Categories: COFFEE, TEA, BEVERAGES, PASTRIES, SNACKS, DESSERTS

### POST /menu (Admin Only)
Add new menu item.

**Request:**
```json
{
    "name": "Flat White",
    "category": "COFFEE",
    "price": 155.00,
    "description": "Velvety microfoam on espresso",
    "isAvailable": true
}
```

### PUT /menu/{id} (Admin Only)
Update menu item.

### DELETE /menu/{id} (Admin Only)
Delete menu item.

---

## Order Endpoints

### POST /orders
Create a new order.

**Request:**
```json
{
    "userId": 1,
    "tableId": 2,
    "orderType": "DINE_IN",
    "notes": "No sugar please",
    "items": [
        {
            "itemId": 1,
            "quantity": 2
        },
        {
            "itemId": 5,
            "quantity": 1
        }
    ]
}
```

**Response:**
```json
{
    "orderId": 1,
    "user": { ... },
    "coffeeTable": { ... },
    "status": "PENDING",
    "totalPrice": 395.00,
    "orderType": "DINE_IN",
    "orderItems": [ ... ],
    "createdAt": "2024-01-15T10:30:00"
}
```

### GET /orders
Get all orders (Admin/Waiter/Chef only).

### GET /orders/{id}
Get order by ID.

### GET /orders/user/{userId}
Get orders for a specific user.

### GET /orders/active
Get all active orders (not delivered/cancelled).

### PUT /orders/{id}/status
Update order status.

**Request:**
```json
{
    "status": "PREPARING"
}
```

**Order Statuses:**
- PENDING
- CONFIRMED
- PREPARING
- READY
- DELIVERED
- CANCELLED

---

## Booking Endpoints

### POST /bookings
Create a new table booking.

**Request:**
```json
{
    "userId": 1,
    "tableId": 3,
    "bookingTime": "2024-01-20T14:00:00",
    "numberOfGuests": 4,
    "specialRequests": "Window seat preferred"
}
```

**Response:**
```json
{
    "bookingId": 1,
    "user": { ... },
    "coffeeTable": { ... },
    "bookingTime": "2024-01-20T14:00:00",
    "numberOfGuests": 4,
    "status": "PENDING",
    "createdAt": "2024-01-15T10:30:00"
}
```

### GET /bookings/user/{userId}
Get bookings for a specific user.

### GET /bookings/tables/available
Get all available tables.

### PUT /bookings/{id}/status (Admin/Waiter)
Update booking status.

**Request:**
```json
{
    "status": "CONFIRMED"
}
```

**Booking Statuses:**
- PENDING
- CONFIRMED
- COMPLETED
- CANCELLED

---

## Analytics Endpoints (Admin Only)

### GET /analytics/summary
Get dashboard summary statistics.

**Response:**
```json
{
    "totalUsers": 150,
    "totalOrders": 450,
    "totalMenuItems": 32,
    "activeTables": 6
}
```

### GET /analytics/orders-per-day
Get orders count per day.

**Response:**
```json
[
    { "date": "2024-01-10", "count": 15 },
    { "date": "2024-01-11", "count": 22 },
    { "date": "2024-01-12", "count": 18 }
]
```

### GET /analytics/revenue
Get revenue statistics.

**Response:**
```json
{
    "totalRevenue": 45680.50,
    "totalOrders": 450
}
```

### GET /analytics/category-distribution
Get menu items count by category.

**Response:**
```json
[
    { "category": "COFFEE", "count": 8 },
    { "category": "TEA", "count": 4 },
    { "category": "DESSERTS", "count": 4 }
]
```

---

## Error Responses

### 400 Bad Request
```json
{
    "success": false,
    "message": "Validation failed",
    "errors": {
        "email": "Email is required"
    }
}
```

### 401 Unauthorized
```json
{
    "success": false,
    "message": "Invalid email or password"
}
```

### 403 Forbidden
```json
{
    "timestamp": "2024-01-15T10:30:00",
    "status": 403,
    "error": "Forbidden",
    "message": "Access denied"
}
```

### 404 Not Found
```json
{
    "success": false,
    "message": "Resource not found"
}
```

---

## Authentication

All protected endpoints require JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

### Example Request with Auth:
```javascript
fetch('http://localhost:8080/api/orders', {
    method: 'GET',
    headers: {
        'Content-Type': 'application/json',
        'Authorization': 'Bearer eyJhbGciOiJIUzI1NiJ9...'
    }
})
```

---

## Role Permissions

| Endpoint | ADMIN | CUSTOMER | WAITER | CHEF |
|----------|-------|----------|--------|------|
| GET /menu | ✓ | ✓ | ✓ | ✓ |
| POST /menu | ✓ | ✗ | ✗ | ✗ |
| GET /orders | ✓ | Own | ✓ | ✓ |
| POST /orders | ✓ | ✓ | ✗ | ✗ |
| PUT /orders/*/status | ✓ | ✗ | ✓ | ✓ |
| GET /analytics/* | ✓ | ✗ | ✗ | ✗ |
| GET /bookings | ✓ | Own | ✓ | ✓ |
| POST /bookings | ✓ | ✓ | ✗ | ✗ |

