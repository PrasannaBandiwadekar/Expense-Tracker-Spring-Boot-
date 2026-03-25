package com.example.prb.controller;

import com.example.prb.model.Expense;
import com.example.prb.model.User;
import com.example.prb.repository.ExpenseRepository;
import com.example.prb.repository.UserRepository;
import com.example.prb.config.JwtUtil;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseRepository expenseRepo;
    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;

    public ExpenseController(ExpenseRepository expenseRepo,
                             UserRepository userRepo,
                             JwtUtil jwtUtil) {
        this.expenseRepo = expenseRepo;
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
    }

    private User getUserFromToken(String token) {
        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");
        }

        String email = jwtUtil.extractUsername(token.substring(7));
        return userRepo.findByEmail(email);
    }

    @GetMapping
    public List<Expense> getUserExpenses(@RequestHeader("Authorization") String token) {
        User user = getUserFromToken(token);
        return expenseRepo.findByUser(user);
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense exp,
                             @RequestHeader("Authorization") String token) {

        User user = getUserFromToken(token);
        exp.setUser(user);

        return expenseRepo.save(exp);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        expenseRepo.deleteById(id);
        return "Deleted";
    }
}