package com.Finance.FraudDetection.repository;

import com.Finance.FraudDetection.model.Customer;
import com.Finance.FraudDetection.model.Transaction;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.security.cert.Extension;
import java.util.ArrayList;
import java.util.List;
@Repository
//@Profile("JDBC")
public class CustomerRepository {
    private JdbcTemplate jdbcTemplate;
    private RowMapper<Customer> rowMapper=(rs, rowNum)->new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("account_number"),
            rs.getString("registered_country")
    );
    public CustomerRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
//    private List<Customer>customers=new ArrayList<>();
//    public CustomerRepository(){
//        customers.add(new Customer(1,"Vaishnavi","121","India"));
//        customers.add(new Customer(2,"Alex","1221","Nigeria"));
//        customers.add(new Customer(3,"Kamala","11221","USA"));


    }

    public List<Customer> getCustomers(){

        return jdbcTemplate.query("SELECT * FROM customer",rowMapper);
    }
    public Customer getCustomerById(int id){
//        Extension customer;
        return jdbcTemplate.queryForObject("SELECT * FROM customer WHERE id=?",rowMapper,id);
    }
}

