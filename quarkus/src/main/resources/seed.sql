-- ============================================================
-- SEED completo — Docker profile
-- Usuarios: creados por DevDataSeeder (admin/admin123, user1/user123)
-- Productos: 15 artículos de tecnología variados
-- ============================================================

-- Electrónica de alto rendimiento
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Laptop Pro 15"', 'Laptop de desarrollo, Intel i9, 32GB RAM DDR5, 1TB NVMe SSD, pantalla 4K', 2499.99, 8, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Laptop Ultrabook 14"', 'Ultrabook ligero para productividad, Intel i7, 16GB RAM, 512GB SSD, 1.3kg', 1299.99, 15, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Monitor Gaming 27" QHD', 'Monitor 2560x1440, 165Hz, 1ms, IPS, compatible G-Sync y FreeSync', 449.99, 20, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Monitor Ultrawide 34"', 'Pantalla curva 3440x1440, USB-C 90W, ideal para múltiples ventanas', 699.99, 10, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Periféricos
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Teclado Mecánico RGB', 'Switch Cherry MX Red, 100% anti-ghosting, retroiluminación per-key, aluminio', 129.99, 45, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Ratón Ergonómico Inalámbrico', 'Sensor óptico 4000 DPI, 7 botones programables, batería 70 días, silent click', 59.99, 80, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Auriculares Noise-Cancelling', 'ANC híbrido, 30h de batería, micrófono beamforming, Bluetooth 5.3', 249.99, 30, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Webcam 4K con IA', 'Resolución 4K 30fps, autoencuadre por IA, micrófono estéreo, compatible OBS', 149.99, 25, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Almacenamiento
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'SSD Externo 2TB', 'USB-C 3.2 Gen 2, 1050 MB/s lectura, compacto IP55, ideal para backups', 119.99, 35, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'NVMe M.2 1TB PCIe 5.0', 'Velocidad lectura 14.000 MB/s, escritura 12.000 MB/s, para plataformas Intel 13+', 179.99, 18, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Conectividad y hubs
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Hub USB-C 12 en 1', 'HDMI 4K@60Hz, 2x USB-A 3.0, SD/MicroSD, Ethernet 1Gbps, PD 100W', 79.99, 60, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Switch KVM 4 Puertos', 'Controla 4 PCs con 1 monitor/teclado/ratón, conmutación por hotkey, 4K compatible', 89.99, 12, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Accesorios escritorio
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Soporte Laptop Aluminio', 'Altura ajustable 6 niveles, aluminio aeroespacial, ventilación pasiva, plegable', 49.99, 55, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Alfombrilla XL Control', 'Base antideslizante de 90x40cm, superficie de tela de alta densidad, bordes cosidos', 34.99, 70, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Carga y energía
INSERT INTO product (id, name, description, price, quantity, created_by, created_at, updated_at)
VALUES (nextval('product_seq'), 'Cargador GaN 140W', '2x USB-C PD 3.1 + 1x USB-A, recarga laptop + tablet + móvil a la vez, compacto', 69.99, 40, 'admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
