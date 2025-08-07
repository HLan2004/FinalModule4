package com.codegym.FinalModule4.service.impl;

import com.codegym.FinalModule4.model.Transaction;
import com.codegym.FinalModule4.repository.TransactionRepository;
import com.codegym.FinalModule4.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }

    @Override
    public void save(Transaction tx) {
        transactionRepository.save(tx);
    }

    @Override
    public Transaction findById(String id) {
        Optional<Transaction> optional = transactionRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public void deleteById(String id) {
        transactionRepository.deleteById(id);
    }

    @Override
    public List<Transaction> search(String name, String serviceType) {
        String trimmedName = (name == null || name.trim().isEmpty()) ? null : name.trim();
        String trimmedService = (serviceType == null || serviceType.trim().isEmpty()) ? null : serviceType.trim();
        return transactionRepository.search(trimmedName, trimmedService);
    }
}
