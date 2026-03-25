package com.WS1225.car_rental.service;

import com.WS1225.car_rental.entity.Car;

import java.math.BigDecimal;
import java.util.List;

public interface CarService {

    Car createCar(Car car);

    Car getCar(Integer id);

    List<Car> getAllCars();

    List<Car> searchCars(String keyword);

    Car updateDailyRate(Integer id, BigDecimal newRate);

}