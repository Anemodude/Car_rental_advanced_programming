package com.WS1225.car_rental.service;

import com.WS1225.car_rental.entity.Customer;
import java.util.List;

public interface CustomerService {
    Customer create(Customer c);
    List<Customer> getAll();
}