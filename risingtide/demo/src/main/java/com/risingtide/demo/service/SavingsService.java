package com.risingtide.demo.service;

import org.springframework.stereotype.Service;

import com.risingtide.demo.model.table.Savings;
import com.risingtide.demo.repository.SavingsRepository;

@Service
public class SavingsService extends BaseService<Savings, SavingsRepository> {
}
