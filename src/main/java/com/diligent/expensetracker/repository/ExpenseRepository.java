package com.diligent.expensetracker.repository;

import com.diligent.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();

    public List<Expense> findAll() {
        return expenses;
    }

    public Expense save(Expense expense) {
        expenses.add(expense);
        return expense;
    }

    public void deleteById(Long id) {
        expenses.removeIf(expense -> expense.getId().equals(id));
    }
}