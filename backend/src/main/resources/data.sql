-- Seed Data for Vehicle Service Center
-- Password for all users: password123 (BCrypt encoded)

-- Users (password is BCrypt of 'password123')
INSERT INTO users (username, password, full_name, email, phone, role, enabled, created_at) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Admin User', 'admin@servicecenter.com', '555-0100', 'ADMIN', true, NOW()),
('staff1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'John Mechanic', 'john@servicecenter.com', '555-0101', 'STAFF', true, NOW()),
('staff2', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Jane Technician', 'jane@servicecenter.com', '555-0102', 'STAFF', true, NOW()),
('customer1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Alice Johnson', 'alice@email.com', '555-0201', 'CUSTOMER', true, NOW()),
('customer2', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Bob Smith', 'bob@email.com', '555-0202', 'CUSTOMER', true, NOW());

-- Customers
INSERT INTO customers (first_name, last_name, email, phone, address, user_id, created_at) VALUES
('Alice', 'Johnson', 'alice@email.com', '555-0201', '123 Main St, Springfield', 4, NOW()),
('Bob', 'Smith', 'bob@email.com', '555-0202', '456 Oak Ave, Springfield', 5, NOW()),
('Charlie', 'Brown', 'charlie@email.com', '555-0203', '789 Pine Rd, Springfield', NULL, NOW()),
('Diana', 'Prince', 'diana@email.com', '555-0204', '321 Elm St, Springfield', NULL, NOW()),
('Edward', 'Norton', 'edward@email.com', '555-0205', '654 Maple Dr, Springfield', NULL, NOW());

-- Vehicles
INSERT INTO vehicles (make, model, year, license_plate, vin, color, mileage, customer_id, created_at) VALUES
('Toyota', 'Camry', 2022, 'ABC-1234', 'JT2BF22K1W0123456', 'Silver', 25000, 1, NOW()),
('Honda', 'Civic', 2021, 'DEF-5678', '2HGFB2F50MH123456', 'Blue', 32000, 1, NOW()),
('Ford', 'F-150', 2023, 'GHI-9012', '1FTEW1EP5NFA12345', 'Black', 15000, 2, NOW()),
('BMW', '3 Series', 2022, 'JKL-3456', 'WBA5R1C50MA123456', 'White', 28000, 3, NOW()),
('Tesla', 'Model 3', 2023, 'MNO-7890', '5YJ3E1EA8PF123456', 'Red', 12000, 4, NOW()),
('Chevrolet', 'Malibu', 2020, 'PQR-1122', '1G1ZD5ST8LF123456', 'Gray', 45000, 5, NOW());

-- Appointments
INSERT INTO appointments (customer_id, vehicle_id, appointment_date, appointment_time, service_type, description, status, created_at, updated_at) VALUES
(1, 1, CURRENT_DATE, '09:00:00', 'Oil Change', 'Regular oil change and filter replacement', 'SCHEDULED', NOW(), NOW()),
(1, 2, CURRENT_DATE, '10:30:00', 'Brake Service', 'Front brake pads replacement', 'CONFIRMED', NOW(), NOW()),
(2, 3, CURRENT_DATE, '14:00:00', 'Tire Rotation', 'Rotate all 4 tires', 'SCHEDULED', NOW(), NOW()),
(3, 4, DATEADD(DAY, 1, CURRENT_DATE), '11:00:00', 'Engine Diagnostic', 'Check engine light diagnosis', 'SCHEDULED', NOW(), NOW()),
(4, 5, DATEADD(DAY, 2, CURRENT_DATE), '09:30:00', 'Battery Service', 'Battery health check', 'SCHEDULED', NOW(), NOW());

-- Service Records
INSERT INTO service_records (vehicle_id, customer_id, appointment_id, service_type, description, mechanic_name, status, labor_cost, parts_cost, total_cost, notes, start_date, completion_date, created_at) VALUES
(1, 1, 1, 'Oil Change', 'Full synthetic oil change', 'John Mechanic', 'COMPLETED', 50.00, 35.00, 85.00, 'Used 5W-30 synthetic oil', DATEADD(DAY, -5, NOW()), DATEADD(DAY, -5, NOW()), DATEADD(DAY, -5, NOW())),
(2, 1, 2, 'Brake Service', 'Front brake pads and rotor resurfacing', 'John Mechanic', 'IN_PROGRESS', 120.00, 85.00, 205.00, 'Using ceramic brake pads', NOW(), NULL, NOW()),
(3, 2, NULL, 'Transmission Service', 'Transmission fluid flush and filter', 'Jane Technician', 'COMPLETED', 150.00, 95.00, 245.00, 'Full fluid exchange', DATEADD(DAY, -10, NOW()), DATEADD(DAY, -9, NOW()), DATEADD(DAY, -10, NOW())),
(4, 3, NULL, 'AC Service', 'AC recharge and leak check', 'Jane Technician', 'PENDING', 80.00, 60.00, 140.00, NULL, NULL, NULL, NOW());

-- Inventory
INSERT INTO inventory_items (part_name, part_number, category, supplier, quantity, reorder_level, unit_price, selling_price, location, created_at, updated_at) VALUES
('Oil Filter', 'OF-001', 'Filters', 'AutoParts Inc', 50, 10, 5.00, 12.00, 'Shelf A1', NOW(), NOW()),
('Air Filter', 'AF-001', 'Filters', 'AutoParts Inc', 35, 8, 8.00, 18.00, 'Shelf A2', NOW(), NOW()),
('Brake Pad Set (Front)', 'BP-F001', 'Brakes', 'BrakeMaster Co', 20, 5, 25.00, 55.00, 'Shelf B1', NOW(), NOW()),
('Brake Pad Set (Rear)', 'BP-R001', 'Brakes', 'BrakeMaster Co', 15, 5, 22.00, 50.00, 'Shelf B2', NOW(), NOW()),
('Spark Plug', 'SP-001', 'Engine', 'SparkTech', 100, 20, 3.00, 8.00, 'Shelf C1', NOW(), NOW()),
('5W-30 Synthetic Oil (5L)', 'OIL-530', 'Fluids', 'LubeMax', 30, 10, 15.00, 32.00, 'Shelf D1', NOW(), NOW()),
('Transmission Fluid (1L)', 'TF-001', 'Fluids', 'LubeMax', 25, 8, 12.00, 25.00, 'Shelf D2', NOW(), NOW()),
('Wiper Blade', 'WB-001', 'Body', 'ClearView Parts', 40, 10, 6.00, 15.00, 'Shelf E1', NOW(), NOW()),
('Battery 12V', 'BAT-12V', 'Electrical', 'PowerCell', 3, 5, 60.00, 120.00, 'Shelf F1', NOW(), NOW()),
('Cabin Air Filter', 'CAF-001', 'Filters', 'AutoParts Inc', 4, 5, 10.00, 22.00, 'Shelf A3', NOW(), NOW());

-- Invoices
INSERT INTO invoices (invoice_number, customer_id, service_record_id, labor_charges, parts_charges, tax, discount, total_amount, payment_status, invoice_date, due_date) VALUES
('INV-20240301-1001', 1, 1, 50.00, 35.00, 15.30, 0, 100.30, 'PAID', DATEADD(DAY, -5, NOW()), DATEADD(DAY, 25, NOW())),
('INV-20240310-1002', 2, 3, 150.00, 95.00, 44.10, 0, 289.10, 'PAID', DATEADD(DAY, -10, NOW()), DATEADD(DAY, 20, NOW()));

-- Payments
INSERT INTO payments (invoice_id, amount, payment_method, transaction_id, notes, payment_date) VALUES
(1, 100.30, 'CARD', 'TXN-001234', 'Paid in full', DATEADD(DAY, -5, NOW())),
(2, 289.10, 'CASH', 'TXN-001235', 'Paid in full', DATEADD(DAY, -10, NOW()));

-- Feedback
INSERT INTO feedbacks (customer_id, service_record_id, rating, comment, created_at) VALUES
(1, 1, 5, 'Excellent service! Very quick and professional.', NOW()),
(2, 3, 4, 'Good work on the transmission. Fair pricing.', NOW());
