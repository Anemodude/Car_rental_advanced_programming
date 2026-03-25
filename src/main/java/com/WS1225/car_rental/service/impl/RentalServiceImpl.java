package com.WS1225.car_rental.service.impl;

import com.WS1225.car_rental.entity.Car;
import com.WS1225.car_rental.entity.Customer;
import com.WS1225.car_rental.entity.Rental;
import com.WS1225.car_rental.repository.CarRepository;
import com.WS1225.car_rental.repository.CustomerRepository;
import com.WS1225.car_rental.repository.RentalRepository;
import com.WS1225.car_rental.service.PaymentService;
import com.WS1225.car_rental.service.RentalService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class RentalServiceImpl implements RentalService {

    private final RentalRepository rentalRepository;
    private final CarRepository carRepository;
    private final CustomerRepository customerRepository;
    private final PaymentService paymentService;

    public RentalServiceImpl(RentalRepository rentalRepository,
                             CarRepository carRepository,
                             CustomerRepository customerRepository,
                             PaymentService paymentService) {
        this.rentalRepository = rentalRepository;
        this.carRepository = carRepository;
        this.customerRepository = customerRepository;
        this.paymentService = paymentService;
    }

    @Override
    public Rental rentCar(Integer carId, Integer customerId,
                          LocalDate start, LocalDate end) {

        Car car = carRepository.findById(carId).orElseThrow();
        Customer customer = customerRepository.findById(customerId).orElseThrow();

        long days = ChronoUnit.DAYS.between(start, end);
        BigDecimal total = car.getDailyRate().multiply(BigDecimal.valueOf(days));

        Rental rental = new Rental();
        rental.setCar(car);
        rental.setCustomer(customer);
        rental.setStartDate(start);
        rental.setEndDate(end);
        rental.setTotalPrice(total);

        rental = rentalRepository.save(rental);

        paymentService.processPayment(rental);

        return rental;
    }
}