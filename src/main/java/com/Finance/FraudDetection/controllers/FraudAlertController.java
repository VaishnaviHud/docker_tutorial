package com.Finance.FraudDetection.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud-alerts")
public class FraudAlertController {
    @GetMapping
    public String getAll(){
        return "Alert";
    }
    @GetMapping("/open")
    public String getOpenAlerts(){
        return  "Open Alerts !!!";
    }
    @PutMapping("/{id}/status")
    public String updateStatus(@PathVariable int id){
        return "" +id;
    }

}
