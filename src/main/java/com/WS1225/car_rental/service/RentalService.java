package com.WS1225.car_rental.service;

import com.WS1225.car_rental.entity.Rental;

import java.time.LocalDate;

public interface RentalService {
    Rental rentCar(Integer carId, Integer customerId,
                   LocalDate start, LocalDate end);
}