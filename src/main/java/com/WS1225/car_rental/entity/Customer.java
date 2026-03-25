package com.WS1225.car_rental.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "customers")

public class Customer {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "customer_id")
private Integer customer_id;

@NotBlank(message = "Name is required")
private String name;

@Email(message = "Invalid email")
@NotBlank(message = "Email is required")
@Column(unique = true)
private String email;

@Size(min = 10, max = 20, message = "Phone must be between 10 and 20 characters")
private String phone;

    // getters and setters
public Customer() {}
    public Integer getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}



