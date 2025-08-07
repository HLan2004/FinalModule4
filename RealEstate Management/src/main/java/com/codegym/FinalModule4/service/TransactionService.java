package com.codegym.FinalModule4.service;

import com.codegym.FinalModule4.model.Transaction;

import java.util.List;

public interface TransactionService {
    List<Transaction> findAll();
    void save(Transaction tx);
    Transaction findById(String id);
    void deleteById(String id);
    List<Transaction> search(String name, String serviceType);
}
