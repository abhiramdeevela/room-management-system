-- Seeding data for Home Stay Reservation Management System
USE homestay_db;

-- 1. Insert Roles
INSERT INTO roles (id, name, description) VALUES
(1, 'ROLE_SUPER_ADMIN', 'Super Admin with full system access'),
(2, 'ROLE_ADMIN', 'Administrator for property management and reports'),
(3, 'ROLE_MANAGER', 'Manager supervising reservations, check-ins, check-outs'),
(4, 'ROLE_RECEPTIONIST', 'Receptionist handling reservations, check-ins, payments'),
(5, 'ROLE_CUSTOMER', 'Registered customer booking stays online');

-- 2. Insert Permissions
INSERT INTO permissions (id, name, description) VALUES
(1, 'PERM_SYSTEM_SETTINGS', 'Manage system settings, backup, and restore'),
(2, 'PERM_MANAGE_ROLES', 'Manage roles and user permissions'),
(3, 'PERM_MANAGE_USERS', 'Manage user accounts (CRUD)'),
(4, 'PERM_PROPERTIES_WRITE', 'Create, update, delete properties'),
(5, 'PERM_PROPERTIES_READ', 'View properties details'),
(6, 'PERM_ROOMS_WRITE', 'Create, update, delete rooms and room types'),
(7, 'PERM_ROOMS_READ', 'View rooms and room types'),
(8, 'PERM_RESERVATIONS_WRITE', 'Create, edit, cancel reservations'),
(9, 'PERM_RESERVATIONS_READ', 'View reservation records'),
(10, 'PERM_CHECK_IN_OUT', 'Perform check-in and check-out operations'),
(11, 'PERM_PAYMENTS_WRITE', 'Record payments, process refunds'),
(12, 'PERM_PAYMENTS_READ', 'View payment history'),
(13, 'PERM_REPORTS_VIEW', 'Generate and export reports'),
(14, 'PERM_PROFILE_WRITE', 'Update personal profile and password');

-- 3. Associate Role-Permissions
-- Super Admin: All permissions (1 to 14)
INSERT INTO role_permissions (role_id, permission_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7), (1, 8), (1, 9), (1, 10), (1, 11), (1, 12), (1, 13), (1, 14);

-- Admin: Properties, Rooms, Reservations, Check in/out, Payments, Reports, Profile (Exclude role & system settings management)
INSERT INTO role_permissions (role_id, permission_id) VALUES
(2, 3), (2, 4), (2, 5), (2, 6), (2, 7), (2, 8), (2, 9), (2, 10), (2, 11), (2, 12), (2, 13), (2, 14);

-- Manager: Rooms Read, Reservations Write, Check in/out, Payments Write, Reports, Profile
INSERT INTO role_permissions (role_id, permission_id) VALUES
(3, 7), (3, 8), (3, 9), (3, 10), (3, 11), (3, 12), (3, 13), (3, 14);

-- Receptionist: Rooms Read, Reservations Write, Check in/out, Payments Write, Profile (No Reports)
INSERT INTO role_permissions (role_id, permission_id) VALUES
(4, 7), (4, 8), (4, 9), (4, 10), (4, 11), (4, 12), (4, 14);

-- Customer: Properties Read, Rooms Read, Reservations Write (own), Payments Write (own), Profile
INSERT INTO role_permissions (role_id, permission_id) VALUES
(5, 5), (5, 7), (5, 8), (5, 12), (5, 14);

-- 4. Seed Users
-- Password is BCrypt hash for "admin123": $2a$10$eImiTXuGPkqzWuxoI9.q7uAegLp3aB4Ua45jE1g5T8Y3fI6XlM9Pq
INSERT INTO users (id, username, password, email, phone, role_id, status) VALUES
(1, 'admin', '$2a$10$eImiTXuGPkqzWuxoI9.q7uAegLp3aB4Ua45jE1g5T8Y3fI6XlM9Pq', 'admin@homestay.com', '+1234567890', 1, 'ACTIVE'),
(2, 'manager', '$2a$10$eImiTXuGPkqzWuxoI9.q7uAegLp3aB4Ua45jE1g5T8Y3fI6XlM9Pq', 'manager@homestay.com', '+1234567891', 3, 'ACTIVE'),
(3, 'receptionist', '$2a$10$eImiTXuGPkqzWuxoI9.q7uAegLp3aB4Ua45jE1g5T8Y3fI6XlM9Pq', 'receptionist@homestay.com', '+1234567892', 4, 'ACTIVE');

-- 5. Seed Room Types
INSERT INTO room_types (id, name, capacity, price, description) VALUES
(1, 'Standard Room', 2, 50.00, 'Cozy room with queen-sized bed, desk, and standard amenities.'),
(2, 'Deluxe Room', 2, 80.00, 'Spacious room with king-sized bed, ocean/garden view, and premium amenities.'),
(3, 'Family Room', 4, 120.00, 'Perfect for families. Two double beds, small dining area, and kid-friendly utilities.'),
(4, 'Suite', 2, 180.00, 'Luxury room with separate living room, jacuzzi, and private balcony.');

-- 6. Seed Amenities
INSERT INTO amenities (id, name, description) VALUES
(1, 'WiFi', 'High speed wireless internet'),
(2, 'Air Conditioning', 'Individual climate control AC unit'),
(3, 'Smart TV', 'LED TV with streaming app subscriptions'),
(4, 'Free Parking', 'On-site secure parking space'),
(5, 'Swimming Pool', 'Access to common outdoor swimming pool'),
(6, 'Complementary Breakfast', 'Free morning breakfast buffet');

-- 7. Seed Taxes
INSERT INTO taxes (id, name, percentage, active) VALUES
(1, 'GST/VAT', 12.00, 1),
(2, 'Service Charge', 5.00, 1);

-- 8. Seed Discounts & Coupons
INSERT INTO discounts (id, name, percentage, amount, active) VALUES
(1, 'Seasonal Autumn Discount', 10.00, NULL, 1),
(2, 'Loyalty Discount', NULL, 15.00, 1);

INSERT INTO coupons (id, code, percentage, amount, active, expiry_date) VALUES
(1, 'WELCOME50', 50.00, NULL, 1, '2027-12-31'),
(2, 'FLAT20', NULL, 20.00, 1, '2027-12-31');

-- 9. Seed Settings
INSERT INTO settings (setting_key, setting_value, category) VALUES
('company_name', 'Cozy Stays Home Stay Ltd.', 'COMPANY'),
('company_email', 'contact@cozystays.com', 'COMPANY'),
('company_phone', '+1-800-555-0199', 'COMPANY'),
('company_address', '123 Paradise Valley, Suite 100, Scenic Hills, CA 90210', 'COMPANY'),
('currency_code', 'USD', 'COMPANY'),
('currency_symbol', '$', 'COMPANY'),
('timezone', 'America/Los_Angeles', 'COMPANY'),
('check_in_time', '14:00', 'BOOKING'),
('check_out_time', '11:00', 'BOOKING'),
('cancellation_policy', 'Free cancellation up to 24 hours before check-in date. Late cancellations will be charged a 1-night fee.', 'BOOKING'),
('default_tax_rate', '12.00', 'BOOKING'),
('email_host', 'smtp.cozystays.com', 'EMAIL'),
('email_port', '587', 'EMAIL'),
('email_username', 'noreply@cozystays.com', 'EMAIL'),
('email_password', 'secure_password_123', 'EMAIL'),
('email_enable_ssl', 'true', 'EMAIL'),
('theme_mode', 'dark', 'THEME'),
('primary_color', '#6366f1', 'THEME'),
('secondary_color', '#ec4899', 'THEME');
