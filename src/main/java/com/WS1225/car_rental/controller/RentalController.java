package com.WS1225.car_rental.controller;

import com.WS1225.car_rental.entity.Rental;
import com.WS1225.car_rental.service.RentalService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    public Rental rentCar(@RequestParam Integer carId,
                          @RequestParam Integer customerId,
                          @RequestParam String start,
                          @RequestParam String end) {

        return rentalService.rentCar(
                carId,
                customerId,
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }
}