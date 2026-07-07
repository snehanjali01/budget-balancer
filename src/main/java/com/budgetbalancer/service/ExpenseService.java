package com.budgetbalancer.service;

import com.budgetbalancer.model.Expense;
import com.budgetbalancer.repository.ExpenseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ExpenseService {

    private static final Logger log = LoggerFactory.getLogger(ExpenseService.class);
    			

    private final ExpenseRepository expenseRepository;

    @Autowired				
    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Expense addExpense(Expense expense) {
        log.info("Adding new expense: {}", expense.getDescription());
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        log.info("Fetching all expenses");
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long id) {
        log.info("Fetching expense with id: {}", id);
        return expenseRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Expense not found with id: " + id));
    }

    public Expense updateExpense(Long id, Expense updatedExpense) {
        log.info("Updating expense with id: {}", id);
        Expense existing = getExpenseById(id);
        existing.setDescription(updatedExpense.getDescription());
        existing.setAmount(updatedExpense.getAmount());
        existing.setCategory(updatedExpense.getCategory());
        existing.setDate(updatedExpense.getDate());
        return expenseRepository.save(existing);
    }

    public void deleteExpense(Long id) {
        log.info("Deleting expense with id: {}", id);
        if (!expenseRepository.existsById(id)) {
            throw new NoSuchElementException("Expense not found with id: " + id);
        }
        expenseRepository.deleteById(id);
    }
}
