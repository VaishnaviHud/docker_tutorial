package com.Finance.FraudDetection.model;

public class Customer {
    private int id;
    private  String name;
    private String accountNumber;
    private String registeredCountry;

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getRegisteredCountry() {
        return registeredCountry;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setRegisterdCountry(String registerdCountry) {
        this.registeredCountry = registerdCountry;
    }

    public Customer(int id, String name, String accountNumber, String registerdCountry) {
        this.id = id;
        this.name = name;
        this.accountNumber = accountNumber;
        this.registeredCountry = registerdCountry;
    }
}
