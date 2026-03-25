package com.WS1225.car_rental.controller;

import com.WS1225.car_rental.entity.Car;
import com.WS1225.car_rental.service.CarService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService)
    {
        this.carService = carService;
    }

    @PostMapping
    public Car createCar(@RequestBody Car car) {
        return carService.createCar(car);
    }

    @GetMapping("/{id}")
    public Car getCar(@PathVariable Integer id)
    {
        return carService.getCar(id);
    }

    @GetMapping
    public List<Car> getAllCars()
    {
        return carService.getAllCars();
    }

    @GetMapping("/search")
    public List<Car> searchCars(@RequestParam String keyword)
    {
        return carService.searchCars(keyword);
    }

    @PutMapping("{id}/dailyrate")
    public Car updateDailyRate(
            @PathVariable Integer id,
            @RequestBody BigDecimal newRate
    ) {
        return carService.updateDailyRate(id, newRate);
    }
}