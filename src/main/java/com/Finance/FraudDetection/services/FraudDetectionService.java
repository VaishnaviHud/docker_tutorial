package com.Finance.FraudDetection.services;

import com.Finance.FraudDetection.model.Customer;
import com.Finance.FraudDetection.model.Transaction;
import com.Finance.FraudDetection.repository.CustomerRepository;
import com.Finance.FraudDetection.repository.ITransactionRepository;
//import com.Finance.FraudDetection.repository.InMemoryTransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class FraudDetectionService {
    private ITransactionRepository transactionRepository;
    private CustomerRepository customerRepository;
    public FraudDetectionService(ITransactionRepository transactionRepository, CustomerRepository customerRepository){
        this.transactionRepository=transactionRepository;
        this.customerRepository=customerRepository;
    }
    public List<Transaction>getAllTransactions(){
        return transactionRepository.findAll();
    }

    //getTransactionByID()
    public Transaction getTransactionById(int id){
        return transactionRepository.findById(id);
    }
    public  Transaction processTransaction(Transaction transaction){
       int newGeneratedIdTxn=  transactionRepository.save(transaction);
       transaction.setId(newGeneratedIdTxn);
       List<String>reasons =new ArrayList<>();
       //FraudDetection
        //rule1->High Amount if()
        int riskScore=0;
        if(transaction.getAmount().compareTo(new BigDecimal(1000000))>0){
            reasons.add("High transaction amount " + transaction.getAmount());
            riskScore+=40;
        }
        //rule 2->Odd Hours
        int hour=transaction.getTxnTimestamp().getHour();
        if(hour>=0 && hour<5){
            reasons.add("Transaction made during odd hours" +hour);
            riskScore+=20;
        }
        //rule 3->location mismatch

        Customer customer=customerRepository.getCustomerById(transaction.getCustomerid());
        if(customer!=null && !customer.getRegisteredCountry().equalsIgnoreCase(transaction.getTxnCountry())){
            reasons.add("Customer country mismatched" + transaction.getTxnCountry());
            riskScore+=30;
        }
//        String transactionStatus=transaction.getStatus();

        if(!reasons.isEmpty()){
            //update transaction status as flagged
              transactionRepository.updateStatus(transaction.getId(),"FLAGGED");
//          transaction.setStatus("FLAGGED");
        }
        else{
            //update transaction status as success
//            transactionStatus="Success";
            transactionRepository.updateStatus(transaction.getId(), "SUCCESS");

//            transaction.setStatus("SUCCESS");

        }



         return transaction;
    }


}
