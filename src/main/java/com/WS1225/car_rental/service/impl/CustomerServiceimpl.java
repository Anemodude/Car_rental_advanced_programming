package com.WS1225.car_rental.service.impl;
import com.WS1225.car_rental.entity.Customer;
import com.WS1225.car_rental.repository.CustomerRepository;
import com.WS1225.car_rental.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CustomerServiceimpl implements CustomerService {

    @Autowired
    private CustomerRepository repo;

    @Override
    public Customer create(Customer c) {
        return repo.save(c);
    }

    @Override
    public List<Customer> getAll() {
        return repo.findAll();
    }
}

