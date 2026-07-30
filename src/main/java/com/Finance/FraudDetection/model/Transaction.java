package com.Finance.FraudDetection.model;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    @NotNull(message="ID Cannot be null")
    private int id;
    @NotNull(message="CID Cannot be null")
    private int customerid;
    private BigDecimal amount;
    private LocalDateTime txnTimestamp;
    private String txnCountry;
    private String status ;//(processed/flagged)

    public Transaction(int id, int customerId, BigDecimal amount, String txnCountry, LocalDateTime txnTimestamp, String status) {
        this.id = id;
        this.customerid = customerid;
        this.amount = amount;
        this.txnTimestamp = txnTimestamp;
        this.txnCountry = txnCountry;
        this.status = status;
    }

    public int getCustomerid() {
        return customerid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTxnCountry() {
        return txnCountry;
    }

    public void setTxnCountry(String txnCountry) {
        this.txnCountry = txnCountry;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getTxnTimestamp() {
        return txnTimestamp;
    }

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setTxnTimestamp(LocalDateTime txnTimestamp) {
        this.txnTimestamp = txnTimestamp;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }



}
