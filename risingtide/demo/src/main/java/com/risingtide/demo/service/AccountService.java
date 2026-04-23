package com.risingtide.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.risingtide.demo.model.table.Account;
import com.risingtide.demo.repository.AccountRepository;

@Service
public class AccountService extends BaseService<Account, AccountRepository> {
    
   public Optional<Account> findByCustomerNameAndEmail(String customerName, String customerEmail){
        return repository.findByCustomerNameAndCustomerEmail(customerName, customerEmail);
   }

}
