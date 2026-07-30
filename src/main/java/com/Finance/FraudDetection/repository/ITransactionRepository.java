package com.Finance.FraudDetection.repository;

import com.Finance.FraudDetection.model.Transaction;

import java.util.List;

public interface ITransactionRepository {
    List<Transaction> findAll();

    Transaction findById(int id);

    int save(Transaction transaction);

    void updateStatus(int id, String status);
}
