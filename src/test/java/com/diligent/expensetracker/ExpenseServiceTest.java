package com.diligent.expensetracker;

import com.diligent.expensetracker.model.Expense;
import com.diligent.expensetracker.repository.ExpenseRepository;
import com.diligent.expensetracker.service.ExpenseService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ExpenseServiceTest {

    private ExpenseService service;

    @BeforeEach
    void setup() {
        ExpenseRepository repository = new ExpenseRepository();
        service = new ExpenseService(repository);
    }

    @Test
    void testAddExpense() {

        Expense expense = new Expense(
                1L,
                "Lunch",
                200,
                "Food",
                LocalDate.now());

        service.addExpense(expense);

        assertEquals(1, service.getAllExpenses().size());
    }

    @Test
    void testGetAllExpenses() {

        service.addExpense(
                new Expense(1L, "Lunch", 200,
                        "Food", LocalDate.now()));

        service.addExpense(
                new Expense(2L, "Bus", 100,
                        "Travel", LocalDate.now()));

        assertEquals(2, service.getAllExpenses().size());
    }

    @Test
    void testFilterCategory() {

        service.addExpense(
                new Expense(1L, "Lunch", 200,
                        "Food", LocalDate.now()));

        service.addExpense(
                new Expense(2L, "Bus", 100,
                        "Travel", LocalDate.now()));

        assertEquals(1,
                service.getByCategory("Food").size());
    }

    @Test
    void testTotalExpenses() {

        service.addExpense(
                new Expense(1L, "Lunch", 200,
                        "Food", LocalDate.now()));

        service.addExpense(
                new Expense(2L, "Bus", 100,
                        "Travel", LocalDate.now()));

        assertEquals(300,
                service.getTotal());
    }

    @Test
    void testDeleteExpense() {

        service.addExpense(
                new Expense(1L, "Lunch", 200,
                        "Food", LocalDate.now()));

        service.deleteExpense(1L);

        assertEquals(0,
                service.getAllExpenses().size());
    }

}