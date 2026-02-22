CREATE TABLE product_order (
 order_id BIGINT PRIMARY KEY,
 product_id BIGINT,
 product_name VARCHAR(50),
 quantity INT,
 status VARCHAR(20),
 order_date DATE
);