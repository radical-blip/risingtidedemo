package com.risingtide.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.risingtide.demo.model.records.CreateAccountRequestRecord;
import com.risingtide.demo.model.records.CreateAccountResponseRecord;
import com.risingtide.demo.model.records.CustomerInquiryResponseRecord;
import com.risingtide.demo.service.AccountManagementService;

@RestController
public class AccountController {

    public AccountManagementService accountManagementService;

    @Autowired
    public AccountController(AccountManagementService accountManagementService){
        this.accountManagementService = accountManagementService;   
    }

    
    @PostMapping("/api/v1/account")
    public ResponseEntity<CreateAccountResponseRecord> createAccount(@RequestBody CreateAccountRequestRecord request){
        try {
            request.validateRequest();
        } catch (NullPointerException e) {
            return ResponseEntity.badRequest().body(new CreateAccountResponseRecord(null, 400, e.getMessage()));
        }
        CreateAccountResponseRecord response = null;
        try {
            response = accountManagementService.createNewAccount(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new CreateAccountResponseRecord(null, 400, e.getMessage()));
        }
    }

    @GetMapping("/api/v1/account/{customerNumber}")
    public ResponseEntity<CustomerInquiryResponseRecord> customerInquiry(@PathVariable(required = true) Integer customerNumber){
        CustomerInquiryResponseRecord response = null;
        try {
            response = accountManagementService.customerInquiry(customerNumber);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new CustomerInquiryResponseRecord(400, e.getMessage()));
        }
    }
    
}
