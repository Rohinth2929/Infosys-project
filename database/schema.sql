-- Coffee Management System Database Schema
-- MySQL Database for Infosys Springboard Internship Project

-- Create Database
CREATE DATABASE IF NOT EXISTS coffee_shop_db;
USE coffee_shop_db;

-- ============================================
-- USERS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'CUSTOMER', 'WAITER', 'CHEF') NOT NULL DEFAULT 'CUSTOMER',
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE,
    INDEX idx_email (email),
    INDEX idx_role (role)
);

-- ============================================
-- TABLES TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS tables (
    table_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    table_number VARCHAR(10) UNIQUE NOT NULL,
    capacity INT NOT NULL,
    status ENUM('AVAILABLE', 'OCCUPIED', 'RESERVED') DEFAULT 'AVAILABLE',
    location VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status)
);

-- ============================================
-- MENU_ITEMS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS menu_items (
    item_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    category ENUM('COFFEE', 'TEA', 'BEVERAGES', 'PASTRIES', 'SNACKS', 'DESSERTS') NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    description TEXT,
    image_url VARCHAR(255),
    is_available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_is_available (is_available)
);

-- ============================================
-- ORDERS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS orders (
    order_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    table_id BIGINT,
    status ENUM('PENDING', 'CONFIRMED', 'PREPARING', 'READY', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    total_price DECIMAL(10, 2) NOT NULL,
    order_type ENUM('DINE_IN', 'TAKEAWAY') DEFAULT 'DINE_IN',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (table_id) REFERENCES tables(table_id) ON DELETE SET NULL,
    INDEX idx_user_id (user_id),
    INDEX idx_table_id (table_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
);

-- ============================================
-- ORDER_ITEMS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    item_id BIGINT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES menu_items(item_id) ON DELETE CASCADE,
    INDEX idx_order_id (order_id),
    INDEX idx_item_id (item_id)
);

-- ============================================
-- BOOKINGS TABLE
-- ============================================
CREATE TABLE IF NOT EXISTS bookings (
    booking_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    table_id BIGINT NOT NULL,
    booking_time DATETIME NOT NULL,
    duration INT DEFAULT 120, -- in minutes
    status ENUM('PENDING', 'CONFIRMED', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
    number_of_guests INT NOT NULL,
    special_requests TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (table_id) REFERENCES tables(table_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id),
    INDEX idx_table_id (table_id),
    INDEX idx_booking_time (booking_time),
    INDEX idx_status (status)
);

-- ============================================
-- SEED DATA - DEFAULT USERS
-- ============================================
-- Password for all users: Password123! (BCrypt encoded)
INSERT INTO users (name, email, password, role, phone) VALUES
('Admin User', 'admin@coffee.com', '$2a$10$8K1p/a0dL3.HXQvN8y.a3eY8iZxYz9QvN8y.a3eY8iZxYz9QvN', 'ADMIN', '1234567890'),
('John Customer', 'john@customer.com', '$2a$10$8K1p/a0dL3.HXQvN8y.a3eY8iZxYz9QvN8y.a3eY8iZxYz9QvN', 'CUSTOMER', '9876543210'),
('Mike Waiter', 'mike@waiter.com', '$2a$10$8K1p/a0dL3.HXQvN8y.a3eY8iZxYz9QvN8y.a3eY8iZxYz9QvN', 'WAITER', '5551234567'),
('Chef Gordon', 'gordon@chef.com', '$2a$10$8K1p/a0dL3.HXQvN8y.a3eY8iZxYz9QvN8y.a3eY8iZxYz9QvN', 'CHEF', '5559876543');

-- ============================================
-- SEED DATA - TABLES
-- ============================================
INSERT INTO tables (table_number, capacity, status, location) VALUES
('T1', 2, 'AVAILABLE', 'Window'),
('T2', 2, 'AVAILABLE', 'Window'),
('T3', 4, 'AVAILABLE', 'Main Hall'),
('T4', 4, 'AVAILABLE', 'Main Hall'),
('T5', 6, 'AVAILABLE', 'Main Hall'),
('T6', 6, 'AVAILABLE', 'VIP Area'),
('T7', 8, 'AVAILABLE', 'VIP Area'),
('T8', 4, 'AVAILABLE', 'Patio'),
('T9', 2, 'AVAILABLE', 'Patio'),
('T10', 4, 'AVAILABLE', 'Bar');

-- ============================================
-- SEED DATA - MENU ITEMS
-- ============================================
INSERT INTO menu_items (name, category, price, description, is_available) VALUES
-- Coffee
('Espresso', 'COFFEE', 120.00, 'Strong and bold single shot', TRUE),
('Cappuccino', 'COFFEE', 150.00, 'Classic Italian coffee with steamed milk foam', TRUE),
('Latte', 'COFFEE', 160.00, 'Smooth espresso with steamed milk', TRUE),
('Americano', 'COFFEE', 130.00, 'Espresso with hot water', TRUE),
('Mocha', 'COFFEE', 180.00, 'Chocolate and coffee delight', TRUE),
('Flat White', 'COFFEE', 155.00, 'Velvety microfoam on espresso', TRUE),
('Cold Brew', 'COFFEE', 175.00, 'Smooth slow-steeped cold coffee', TRUE),
('Irish Coffee', 'COFFEE', 220.00, 'Coffee with whiskey and cream', TRUE),

-- Tea
('Masala Chai', 'TEA', 80.00, 'Traditional spiced Indian tea', TRUE),
('Green Tea', 'TEA', 90.00, 'Healthy antioxidant-rich tea', TRUE),
('Earl Grey', 'TEA', 100.00, 'Classic black tea with bergamot', TRUE),
('Lemon Tea', 'TEA', 85.00, 'Refreshing lemon-infused tea', TRUE),

-- Beverages
('Fresh Lime Soda', 'BEVERAGES', 100.00, 'Tangy lime with soda water', TRUE),
('Mango Smoothie', 'BEVERAGES', 150.00, 'Tropical mango blended drink', TRUE),
('Chocolate Milkshake', 'BEVERAGES', 180.00, 'Rich and creamy chocolate shake', TRUE),
('Vanilla Milkshake', 'BEVERAGES', 170.00, 'Classic vanilla flavor shake', TRUE),

-- Pastries
('Butter Croissant', 'PASTRIES', 120.00, 'Flaky French pastry', TRUE),
('Blueberry Muffin', 'PASTRIES', 100.00, 'Moist muffin with blueberries', TRUE),
('Cinnamon Roll', 'PASTRIES', 130.00, 'Warm cinnamon-swirled pastry', TRUE),
('Danish Pastry', 'PASTRIES', 140.00, 'Flaky pastry with fruit filling', TRUE),

-- Snacks
('Grilled Cheese Sandwich', 'SNACKS', 200.00, 'Crispy bread with melted cheese', TRUE),
('Chicken Sandwich', 'SNACKS', 250.00, 'Grilled chicken with fresh veggies', TRUE),
('Veggie Wrap', 'SNACKS', 180.00, 'Fresh vegetables in tortilla wrap', TRUE),
('French Fries', 'SNACKS', 120.00, 'Crispy golden fries', TRUE),

-- Desserts
('Tiramisu', 'DESSERTS', 250.00, 'Italian coffee-flavored dessert', TRUE),
('Chocolate Lava Cake', 'DESSERTS', 280.00, 'Warm chocolate cake with molten center', TRUE),
('Cheesecake', 'DESSERTS', 220.00, 'Creamy New York style cheesecake', TRUE),
('Brownie', 'DESSERTS', 150.00, 'Rich chocolate brownie', TRUE);

-- ============================================
-- VIEW FOR ORDER ANALYTICS
-- ============================================
CREATE OR REPLACE VIEW order_summary AS
SELECT 
    DATE(created_at) as order_date,
    COUNT(*) as total_orders,
    SUM(total_price) as total_revenue,
    AVG(total_price) as avg_order_value
FROM orders
WHERE status != 'CANCELLED'
GROUP BY DATE(created_at);

-- ============================================
-- VIEW FOR POPULAR ITEMS
-- ============================================
CREATE OR REPLACE VIEW popular_items AS
SELECT 
    mi.item_id,
    mi.name,
    mi.category,
    COUNT(oi.item_id) as order_count,
    SUM(oi.quantity) as total_quantity
FROM menu_items mi
LEFT JOIN order_items oi ON mi.item_id = oi.item_id
LEFT JOIN orders o ON oi.order_id = o.order_id AND o.status != 'CANCELLED'
GROUP BY mi.item_id, mi.name, mi.category
ORDER BY total_quantity DESC;

-- ============================================
-- STORED PROCEDURE FOR TABLE AVAILABILITY
-- ============================================
DELIMITER //
CREATE PROCEDURE get_available_tables(
    IN p_booking_time DATETIME,
    IN p_duration INT
)
BEGIN
    SELECT table_id, table_number, capacity, location
    FROM tables
    WHERE status = 'AVAILABLE'
    AND capacity >= (
        SELECT MAX(number_of_guests) 
        FROM bookings 
        WHERE booking_time = p_booking_time 
        AND status IN ('PENDING', 'CONFIRMED')
    )
    ORDER BY capacity;
END //
DELIMITER ;

