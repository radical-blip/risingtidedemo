package com.risingtide.demo.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.risingtide.demo.model.table.Account;

@Repository
public interface AccountRepository extends BaseRepository<Account> {

    Optional<Account> findByCustomerNameAndCustomerEmail(String customerName, String customerEmail);
}
