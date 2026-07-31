package com.Finance.FraudDetection.controllers;

import com.Finance.FraudDetection.model.Transaction;
import com.Finance.FraudDetection.services.FraudDetectionService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/transactions")
public class TransactionController {
    private FraudDetectionService fraudDetectionService;
    public TransactionController(FraudDetectionService fraudDetectionService){
        this.fraudDetectionService=fraudDetectionService;
    }
    @GetMapping
    public List<Transaction>getAll(){
        return fraudDetectionService.getAllTransactions();
    }
    @GetMapping("/{id}")
    public Transaction getByID(@PathVariable int id){
        return fraudDetectionService.getTransactionById(id);
    }
    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction){
        return fraudDetectionService.processTransaction(transaction);
    }
}
