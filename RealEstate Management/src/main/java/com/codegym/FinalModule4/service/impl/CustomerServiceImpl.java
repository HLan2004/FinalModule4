package com.codegym.FinalModule4.service.impl;

import com.codegym.FinalModule4.model.Customer;
import com.codegym.FinalModule4.repository.CustomerRepository;
import com.codegym.FinalModule4.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }
}
