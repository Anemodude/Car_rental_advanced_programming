CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    rental_id INT,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,

    FOREIGN KEY (rental_id) REFERENCES rentals(rental_id)
);