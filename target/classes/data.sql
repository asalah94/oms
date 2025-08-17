INSERT INTO users(username,password,roles) VALUES
('admin', '{bcrypt}$2a$10$Wz1g3jzQ1sJfUq9gBf0yI.8FjCwQz8j8d8w8qZbB0m8lXzV4s6r5i', 'ROLE_USER');
-- password hash corresponds to 'admin123' (BCrypt)

INSERT INTO customer(name,email,mobile) VALUES
('Ahmed Ali','ahmed@example.com','01000000000'),
('Sara Mostafa','sara@example.com','01000000001');

INSERT INTO product(name,description,price,stock) VALUES
('Laptop','15-inch business laptop', 25000.00, 10),
('Mouse','Wireless mouse', 300.00, 50),
('Keyboard','Mechanical keyboard', 1200.00, 20);
