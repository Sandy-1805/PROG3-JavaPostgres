CREATE TABLE Product (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL CHECK (price >= 0),
    creation_datetime TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Product_category (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    product_id INT NOT NULL,
    FOREIGN KEY (product_id) REFERENCES Product(id) ON DELETE CASCADE
);

CREATE INDEX idx_product_name ON Product(name);
CREATE INDEX idx_category_name ON Product_category(name);
CREATE INDEX idx_product_category ON Product_category(product_id);