USE stylecart;

-- Insert Admin User (Password is 'admin' hashed with BCrypt)
INSERT INTO users (name, email, password, role) VALUES 
('Admin', 'admin@stylecart.com', '$2a$10$wY9e3p.mD/9UoO60tY.8Uu.E/wA8xQ/rA5GqA5.w.rTq3h70Wv7kC', 'ROLE_ADMIN'),
('Test User', 'user@stylecart.com', '$2a$10$wY9e3p.mD/9UoO60tY.8Uu.E/wA8xQ/rA5GqA5.w.rTq3h70Wv7kC', 'ROLE_USER');

-- Insert Products
INSERT INTO products (name, category, price, size, description, image_url) VALUES 
('Classic White T-Shirt', 'Men', 19.99, 'M', 'A comfortable and stylish classic white t-shirt for everyday wear.', 'assets/men_tshirt.jpg'),
('Blue Denim Jacket', 'Men', 59.99, 'L', 'High quality blue denim jacket.', 'assets/men_jacket.jpg'),
('Summer Floral Dress', 'Women', 39.99, 'S', 'Light and breezy floral dress perfect for summer days.', 'assets/women_dress.jpg'),
('Leather Handbag', 'Women', 89.99, 'One Size', 'Elegant leather handbag with plenty of space.', 'assets/women_bag.jpg'),
('Running Sneakers', 'Men', 79.99, '10', 'Breathable and lightweight running sneakers.', 'assets/men_shoes.jpg'),
('Evening Gown', 'Women', 120.00, 'M', 'Stunning evening gown for special occasions.', 'assets/women_gown.jpg');
