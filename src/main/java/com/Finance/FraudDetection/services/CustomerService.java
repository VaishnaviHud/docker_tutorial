package com.Finance.FraudDetection.services;

import com.Finance.FraudDetection.model.Customer;
import com.Finance.FraudDetection.model.Transaction;
import com.Finance.FraudDetection.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerService {
    private CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository=customerRepository;

    }

    public List<Customer> getAllCustomer(){
        return customerRepository.getCustomers();
    }

    public Customer findById(int id){
        return customerRepository.getCustomerById(id);
    }
}

