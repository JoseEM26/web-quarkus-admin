-- Default users are seeded programmatically by DevDataSeeder.java
-- (password "admin123" is BCrypt-hashed at runtime, ensuring correctness)

-- Default products
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Laptop Pro', 'High-performance development laptop', 1299.99, 15, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Wireless Mouse', 'Ergonomic wireless mouse', 29.99, 100, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Mechanical Keyboard', 'RGB mechanical keyboard', 89.99, 50, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
