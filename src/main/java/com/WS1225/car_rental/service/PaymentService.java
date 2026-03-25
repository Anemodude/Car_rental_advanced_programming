package com.WS1225.car_rental.service;

import com.WS1225.car_rental.entity.Rental;

public interface PaymentService {
    void processPayment(Rental rental);
}