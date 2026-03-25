package com.WS1225.car_rental.service.impl;

import com.WS1225.car_rental.entity.Payment;
import com.WS1225.car_rental.entity.Rental;
import com.WS1225.car_rental.repository.PaymentRepository;
import com.WS1225.car_rental.service.PaymentService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Async
    @Override
    public void processPayment(Rental rental) {

        try {
            // payment logic to apply
            Payment payment = new Payment();
            payment.setRental(rental);
            payment.setAmount(rental.getTotalPrice());
            payment.setPaymentDate(LocalDateTime.now());

            paymentRepository.save(payment);

        } catch (Exception e) {
            // prints any error
            e.printStackTrace();
        }

        Payment payment = new Payment();
        payment.setRental(rental);
        payment.setAmount(rental.getTotalPrice());
        paymentRepository.save(payment);

        System.out.println("Payment processed for rental " + rental.getId());
    }
}