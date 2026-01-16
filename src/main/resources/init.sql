-- Таблица заказчиков (customers)
CREATE TABLE IF NOT EXISTS customers (
    id SERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    address TEXT
);

-- Таблица кондитеров (confectioners)
CREATE TABLE IF NOT EXISTS confectioners (
    id SERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    phone VARCHAR(20),
    image_url TEXT,
    rating DECIMAL(3,2) DEFAULT 5.0
);

-- Таблица тортов (cakes)
CREATE TABLE IF NOT EXISTS cakes (
    id SERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    sku VARCHAR(50),
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    image_url TEXT,
    category VARCHAR(100),
);

-- Связующая таблица кондитер-торт (M:M)
CREATE TABLE IF NOT EXISTS confectioner_cake (
    confectioner_id BIGINT REFERENCES confectioners(id) ON DELETE CASCADE,
    cake_id BIGINT REFERENCES cakes(id) ON DELETE CASCADE,
    PRIMARY KEY (confectioner_id, cake_id)
);

-- Таблица заказов (связывает customer, confectioner, cake)
-- Реализует связь M:M между Customer и Cake
-- И связь 1:M между Customer и Confectioner
CREATE TABLE IF NOT EXISTS orders (
    id SERIAL PRIMARY KEY,
    customer_id BIGINT REFERENCES customers(id) ON DELETE CASCADE,
    confectioner_id BIGINT REFERENCES confectioners(id) ON DELETE CASCADE,
    cake_id BIGINT REFERENCES cakes(id) ON DELETE CASCADE,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) DEFAULT 'Новый',
    total_price DECIMAL(10,2)
);

CREATE INDEX IF NOT EXISTS idx_orders_customer ON orders(customer_id);
CREATE INDEX IF NOT EXISTS idx_orders_confectioner ON orders(confectioner_id);
CREATE INDEX IF NOT EXISTS idx_confectioner_cake_confectioner ON confectioner_cake(confectioner_id);

-- Тестовые данные: Кондитеры
INSERT INTO confectioners (name, description, phone, image_url, rating) VALUES
('Мария Сладкова', 'Мастер классических тортов с 10-летним опытом. Специализируется на свадебных тортах.', '+7 (999) 123-45-01', 'https://images.unsplash.com/photo-1607631568010-a87245c0daf8?w=400', 4.9),
('Анна Кремова', 'Создаёт авторские десерты в современном стиле. Победитель конкурса "Лучший кондитер 2023".', '+7 (999) 123-45-02', 'https://images.unsplash.com/photo-1556911220-e15b29be8c8f?w=400', 4.8),
('Елена Бисквитова', 'Специалист по детским и тематическим тортам. Работает с мастикой и шоколадом.', '+7 (999) 123-45-03', 'https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400', 4.7);

-- Торты
INSERT INTO cakes (name, sku, description, price, old_price, image_url, category, is_new, is_new_year) VALUES
('Торт «Клубничное наслаждение»', 'ta14_1', 'Нежный бисквит с клубничным кремом и свежими ягодами', 4550, 5460, 'https://images.unsplash.com/photo-1565958011703-44f9829ba187?w=400', 'Ягодные', TRUE, FALSE),
('Торт «Ягодная классика»', 'ta1_1', 'Шоколадный торт с ягодами и шоколадной глазурью', 4550, 5460, 'https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=400', 'Шоколадные', TRUE, FALSE),
('Торт «Рождественский венок»', 'tl05_1', 'Праздничный торт с новогодним оформлением', 1590, 1890, 'https://images.unsplash.com/photo-1606890737304-57a1ca8a5b62?w=400', 'Новогодние', FALSE, TRUE),
('Торт «Сливочный Дед Мороз»', 'tl07_1', 'Сливочный торт в виде Деда Мороза', 1590, 1890, 'https://images.unsplash.com/photo-1562440499-64c9a111f713?w=400', 'Новогодние', FALSE, TRUE),
('Торт «Шоколадный рай»', 'ch01_1', 'Три вида шоколада в одном торте', 3990, NULL, 'https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=400', 'Шоколадные', FALSE, FALSE),
('Торт «Медовик»', 'md01_1', 'Классический медовый торт с нежным кремом', 2990, NULL, 'https://images.unsplash.com/photo-1571115177098-24ec42ed204d?w=400', 'Классические', FALSE, FALSE),
('Торт «Наполеон»', 'np01_1', 'Слоёный торт с заварным кремом', 2790, NULL, 'https://images.unsplash.com/photo-1464349095431-e9a21285b5f3?w=400', 'Классические', FALSE, FALSE),
('Торт «Красный бархат»', 'rb01_1', 'Красный бисквит с кремом из сливочного сыра', 3590, 3990, 'https://images.unsplash.com/photo-1616541823729-00fe0aacd32c?w=400', 'Авторские', TRUE, FALSE);

-- Связываем кондитеров с тортами (M:M связь)
-- Мария Сладкова
INSERT INTO confectioner_cake (confectioner_id, cake_id) VALUES
(1, 1), (1, 2), (1, 5), (1, 6);

-- Анна Кремова
INSERT INTO confectioner_cake (confectioner_id, cake_id) VALUES
(2, 1), (2, 3), (2, 4), (2, 7), (2, 8);

-- Елена Бисквитова
INSERT INTO confectioner_cake (confectioner_id, cake_id) VALUES
(3, 2), (3, 3), (3, 4), (3, 5), (3, 6), (3, 8);






