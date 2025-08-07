package com.codegym.FinalModule4.repository;

import com.codegym.FinalModule4.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
