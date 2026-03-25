package com.example.prb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.prb.model.Expense;
import com.example.prb.model.User;
import com.example.prb.repository.ExpenseRepository;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repo;

    public Expense addExpense(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> getExpenses(User user) {
        return repo.findByUser(user);
    }
}
