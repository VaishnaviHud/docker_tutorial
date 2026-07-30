package com.Finance.FraudDetection.repository;

import com.Finance.FraudDetection.model.Transaction;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
@Profile("InMemory")
public class InMemoryTransactionRepository implements ITransactionRepository {
    private List<Transaction> transactions=new ArrayList<>();
    private AtomicInteger idCounter=new AtomicInteger(1);

    @Override
    public List<Transaction>findAll(){
        return transactions;
    }
    @Override
    public Transaction findById(int id){
        for(Transaction transaction:transactions){
            if(transaction.getId()==id){
                return transaction;
            }

        }
        return null;
    }

    @Override
    public int save(Transaction transaction){
        int newId=idCounter.getAndIncrement();
        transactions.add(transaction);
        return newId;
    }

    @Override
    public void updateStatus(int id, String status){

        Transaction txn=findById(id);
        if(txn!=null){
            txn.setStatus(status);
        }

    }
}
