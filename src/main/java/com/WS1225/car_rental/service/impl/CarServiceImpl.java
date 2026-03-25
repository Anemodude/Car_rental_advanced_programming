package com.WS1225.car_rental.service.impl;

import com.WS1225.car_rental.entity.Car;
import com.WS1225.car_rental.repository.CarRepository;
import com.WS1225.car_rental.service.CarService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car createCar(Car car) {
        return carRepository.save(car);
    }

    @Override
    public Car getCar(Integer id) {
        return carRepository.findById(id).orElseThrow(()  -> new RuntimeException("Car not found"));
    }

    @Override
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    @Override
    public Car updateDailyRate(Integer id, BigDecimal newRate) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        car.setDailyRate(newRate);
        return carRepository.save(car);
    }

    @Override
    public List<Car> searchCars(String keyword) {

        // Search Keyword by year 2022-2020
        try {
            Integer year = Integer.parseInt(keyword);
            return carRepository.findByYear(year);
        } catch (NumberFormatException ignored) {}

        // else search by brand/model
        List<Car> byBrand = carRepository.findByBrandContainingIgnoreCase(keyword);
        List<Car> byModel = carRepository.findByModelContainingIgnoreCase(keyword);

        byBrand.addAll(byModel);
        return byBrand;
    }
}