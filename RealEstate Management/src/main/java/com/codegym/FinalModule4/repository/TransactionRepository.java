package com.codegym.FinalModule4.repository;

import com.codegym.FinalModule4.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
    @Query("SELECT t FROM Transaction t WHERE " +
            "(:name IS NULL OR LOWER(t.customer.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:serviceType IS NULL OR t.serviceType = :serviceType)")
    List<Transaction> search(@Param("name") String name, @Param("serviceType") String serviceType);
}
