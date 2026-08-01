package com.diligent.expensetracker.controller;

import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // Add expense
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return service.addExpense(expense);
    }

    // View all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    // Filter by category
    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    // Total expense
    @GetMapping("/total")
    public double getTotal() {
        return service.getTotal();
    }

    // Total by category
    @GetMapping("/total/{category}")
    public double getTotalByCategory(@PathVariable String category) {
        return service.getTotalByCategory(category);
    }

    // Delete expense
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        service.deleteExpense(id);
        return "Expense deleted successfully";
    }

}