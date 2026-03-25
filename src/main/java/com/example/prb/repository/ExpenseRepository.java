package com.example.prb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.prb.model.Expense;
import com.example.prb.model.User;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);   // 🔥 ADD THIS
}