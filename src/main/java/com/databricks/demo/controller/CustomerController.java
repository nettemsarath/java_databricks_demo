package com.databricks.demo.controller;

import com.databricks.demo.entity.Customer;
import com.databricks.demo.service.CustomerService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getCustomers() {
        return customerService.getCustomers();
    }

    @PostMapping
    public Customer createUser(@RequestBody Customer customer) {
        Customer newCustomer = new Customer();
        newCustomer.setName("sarath");
        newCustomer.setEmail("sarath@gmail.com");
        return customerService.saveCustomer(newCustomer);
    }
}
