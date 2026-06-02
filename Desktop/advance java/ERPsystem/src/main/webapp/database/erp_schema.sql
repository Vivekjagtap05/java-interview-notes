-- Create Database
CREATE DATABASE IF NOT EXISTS erp_system;
USE erp_system;

-- 1. Users Table (Authentication)
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('Admin', 'Manager', 'Employee') DEFAULT 'Employee',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT TRUE
);

-- 2. Customers Table
CREATE TABLE customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    company VARCHAR(100),
    total_orders INT DEFAULT 0,
    total_spent DECIMAL(12, 2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 3. Employees Table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    position VARCHAR(50),
    salary DECIMAL(10, 2),
    hire_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 4. Suppliers Table
CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 5. Products Table
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    sku VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    category VARCHAR(50),
    price DECIMAL(10, 2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    reorder_level INT DEFAULT 10,
    supplier_id INT,
    status ENUM('Active', 'Inactive', 'Discontinued') DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id) ON DELETE SET NULL
);

-- 6. Sales Orders Table
CREATE TABLE sales_orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    order_number VARCHAR(50) UNIQUE NOT NULL,
    customer_id INT NOT NULL,
    employee_id INT,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(12, 2) NOT NULL,
    tax_amount DECIMAL(10, 2) DEFAULT 0.00,
    discount DECIMAL(10, 2) DEFAULT 0.00,
    status ENUM('Pending', 'Processing', 'Completed', 'Cancelled') DEFAULT 'Pending',
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id) ON DELETE SET NULL
);

-- 7. Sales Order Items Table
CREATE TABLE sales_order_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(12, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES sales_orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE
);

-- 8. Invoices Table
CREATE TABLE invoices (
    invoice_id INT PRIMARY KEY AUTO_INCREMENT,
    invoice_number VARCHAR(50) UNIQUE NOT NULL,
    order_id INT NOT NULL,
    invoice_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    due_date DATE,
    total_amount DECIMAL(12, 2) NOT NULL,
    paid_amount DECIMAL(12, 2) DEFAULT 0.00,
    status ENUM('Unpaid', 'Partial', 'Paid', 'Overdue') DEFAULT 'Unpaid',
    FOREIGN KEY (order_id) REFERENCES sales_orders(order_id) ON DELETE CASCADE
);

-- Create Indexes for Performance
CREATE INDEX idx_product_sku ON products(sku);
CREATE INDEX idx_customer_email ON customers(email);
CREATE INDEX idx_order_number ON sales_orders(order_number);
CREATE INDEX idx_order_status ON sales_orders(status);
CREATE INDEX idx_invoice_status ON invoices(status);

-- Sample Data
INSERT INTO users (username, email, password_hash, role) VALUES
('admin', 'admin@erp.com', 'admin123', 'Admin'),
('manager', 'manager@erp.com', 'manager123', 'Manager');

INSERT INTO suppliers (name, email, phone, address) VALUES
('Tech Distributors Inc', 'sales@techdist.com', '+1-555-0001', '123 Tech Street, NY'),
('Office Supplies Co', 'info@officesupply.com', '+1-555-0002', '456 Supply Ave, CA');

INSERT INTO products (sku, name, description, category, price, stock_quantity, reorder_level, supplier_id, status) VALUES
('PRD001', 'Laptop Dell XPS 15', 'High-performance laptop', 'Electronics', 1299.99, 45, 10, 1, 'Active'),
('PRD002', 'Office Chair Ergonomic', 'Comfortable office chair', 'Furniture', 299.99, 8, 15, 2, 'Active'),
('PRD003', 'Wireless Mouse Logitech', 'Bluetooth mouse', 'Electronics', 29.99, 120, 20, 1, 'Active'),
('PRD004', 'Standing Desk', 'Adjustable standing desk', 'Furniture', 599.99, 5, 10, 2, 'Active'),
('PRD005', 'Monitor 27 inch 4K', 'Ultra HD monitor', 'Electronics', 399.99, 32, 15, 1, 'Active');

INSERT INTO customers (name, email, phone, company, total_orders, total_spent) VALUES
('Acme Corporation', 'contact@acme.com', '+1-555-0101', 'Acme Corp', 24, 45800.00),
('TechStart Inc', 'info@techstart.com', '+1-555-0102', 'TechStart Inc', 15, 28900.00),
('Global Solutions LLC', 'sales@globalsolutions.com', '+1-555-0103', 'Global Solutions', 31, 67200.00);

INSERT INTO employees (name, email, phone, position, salary, hire_date, is_active) VALUES
('John Smith', 'john@erp.com', '+1-555-0201', 'Sales Manager', 75000.00, '2022-03-15', TRUE),
('Sarah Johnson', 'sarah@erp.com', '+1-555-0202', 'Inventory Specialist', 55000.00, '2023-06-01', TRUE),
('Mike Davis', 'mike@erp.com', '+1-555-0203', 'Accountant', 68000.00, '2021-09-12', TRUE);