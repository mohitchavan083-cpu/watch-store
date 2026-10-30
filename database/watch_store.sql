CREATE DATABASE IF NOT EXISTS watch_store;
USE watch_store;

CREATE TABLE IF NOT EXISTS products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    brand VARCHAR(60) NOT NULL,
    category VARCHAR(40) NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    old_price DECIMAL(12,2),
    description TEXT NOT NULL,
    image_url VARCHAR(1000) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    featured BOOLEAN NOT NULL DEFAULT FALSE,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS contact_messages (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(50),
    message TEXT NOT NULL,
    created_at DATETIME
);

INSERT INTO products
(name,brand,category,price,old_price,description,image_url,stock,featured,active)
VALUES
('Chrono Classic','Titan','Analog',6499.00,7999.00,'A clean everyday chronograph with a premium stainless-steel case and comfortable leather strap.','https://images.unsplash.com/photo-1524805444758-089113d48a6d?auto=format&fit=crop&w=900&q=85',18,1,1),
('Urban Edge','Fossil','Chronograph',8999.00,10999.00,'Modern chronograph styling, bold dial markers and a reliable quartz movement for everyday wear.','https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=900&q=85',14,1,1),
('Executive Steel','Casio','Analog',7499.00,8999.00,'Elegant steel bracelet watch designed for office, events and smart-casual outfits.','https://images.unsplash.com/photo-1539874754764-5a96559165b0?auto=format&fit=crop&w=900&q=85',22,1,1),
('Midnight Sport','Fastrack','Sports',3999.00,4999.00,'Sporty everyday watch with a strong black dial and comfortable strap.','https://images.unsplash.com/photo-1508057198894-247b23fe5ade?auto=format&fit=crop&w=900&q=85',25,1,1),
('Heritage Brown','Timex','Leather',5999.00,6999.00,'Vintage-inspired dial paired with a rich brown leather strap for a timeless look.','https://images.unsplash.com/photo-1523170335258-f5ed11844a49?auto=format&fit=crop&w=900&q=85',16,1,1),
('Minimal Silver','Sonata','Minimal',2999.00,3499.00,'Minimal dial and slim case make this an easy match with any outfit.','https://images.unsplash.com/photo-1495857000853-fe46c8aefc30?auto=format&fit=crop&w=900&q=85',30,0,1),
('Ocean Blue','Titan','Diver',9999.00,11999.00,'A bold blue dial and water-inspired styling for weekend and travel looks.','https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?auto=format&fit=crop&w=900&q=85',11,1,1),
('Golden Luxe','Fossil','Luxury',12999.00,14999.00,'Statement gold-tone finish and refined details for special occasions.','https://images.unsplash.com/photo-1547996160-81dfa63595aa?auto=format&fit=crop&w=900&q=85',8,0,1);
