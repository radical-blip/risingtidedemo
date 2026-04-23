package com.risingtide.demo.service;

import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.risingtide.demo.model.records.CreateAccountRequestRecord;
import com.risingtide.demo.model.records.CreateAccountResponseRecord;
import com.risingtide.demo.model.records.CustomerInquiryResponseRecord;
import com.risingtide.demo.model.table.Account;
import com.risingtide.demo.model.table.Savings;
import com.risingtide.demo.repository.AccountRepository;

@Service
public class AccountManagementService{

    AccountService accountService;
    SavingsService savingsService;

    @Autowired
    public AccountManagementService(AccountService accountService, SavingsService savingsService){
        this.accountService = accountService;
        this.savingsService = savingsService;
    }

    public CreateAccountResponseRecord createNewAccount(CreateAccountRequestRecord request){
        Account newAccount = null;
        Optional<Account> optionalAcc = accountService.findByCustomerNameAndEmail(request.customerName(), request.customerEmail());
        if(optionalAcc.isPresent()){
            newAccount = optionalAcc.get();
            if(newAccount.getSavings().stream().anyMatch(s -> s.getAccountType().equals(request.accountType()))){
                throw new RuntimeException("Account type already exist.");
            }
        }
        else{
            newAccount = new Account(request);
        }
        Savings newSavings = new Savings(request.accountType(), 500.0);
        newSavings = savingsService.save(newSavings);
        Set<Savings> savingsSet = newAccount.getSavings();
        savingsSet.add(newSavings);
        newAccount.setSavings(savingsSet);
        newAccount = accountService.save(newAccount);
        return new CreateAccountResponseRecord(newAccount.getId(), 201, "Customer account created");
    }

    public CustomerInquiryResponseRecord customerInquiry(Integer customerNumber){
        Optional<Account> optionalAcc = accountService.findOptionalById(customerNumber);
        if(optionalAcc.isEmpty()){
            throw new RuntimeException("Customer not found.");
        }
        return new CustomerInquiryResponseRecord(optionalAcc.get(), 302, "Customer Account found");
    }
}
