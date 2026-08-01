package com.diligent.expensetracker.service;

import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository repository;
    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add expense
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Filter by category
    public List<Expense> getByCategory(String category) {
        return repository.findAll()
                .stream().filter(expense -> expense.getCategory()
                        .equalsIgnoreCase(category)).toList();
    }

    // Total expenses
    public double getTotal() {
        return repository.findAll()
                .stream().mapToDouble(expense -> expense.getAmount()).sum();
    }

    // Total by category
    public double getTotalByCategory(String category) {
        return repository.findAll()
                .stream()
                .filter(expense -> expense.getCategory()
                        .equalsIgnoreCase(category))
                .mapToDouble(expense -> expense.getAmount()).sum();       
    }

    // Delete expense
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}