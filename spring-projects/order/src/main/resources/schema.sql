DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS customer;

CREATE TABLE customer (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           email VARCHAR(255) NOT NULL UNIQUE,
                           phone VARCHAR(30),
                           created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE orders (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        customer_id BIGINT NOT NULL,
                        order_number VARCHAR(50) NOT NULL UNIQUE,
                        total_price DECIMAL(12,2) NOT NULL DEFAULT 0,
                        status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
                        ordered_at DATETIME DEFAULT CURRENT_TIMESTAMP,

                        FOREIGN KEY (customer_id) REFERENCES customer(id)
);
