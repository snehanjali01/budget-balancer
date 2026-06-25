package com.budgetbalancer.service;

import com.budgetbalancer.model.Expense;
import com.budgetbalancer.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseService expenseService;

    private Expense expense;

    @BeforeEach
    void setUp() {
        expense = new Expense(1L, "Groceries", 1500.0, "Food", LocalDate.now());
    }

    @Test
    void testAddExpense() {
        when(expenseRepository.save(expense)).thenReturn(expense);

        Expense result = expenseService.addExpense(expense);

        assertNotNull(result);
        assertEquals("Groceries", result.getDescription());
        verify(expenseRepository, times(1)).save(expense);
    }

    @Test
    void testGetAllExpenses() {
        Expense expense2 = new Expense(2L, "Movie", 600.0, "Entertainment", LocalDate.now());
        when(expenseRepository.findAll()).thenReturn(Arrays.asList(expense, expense2));

        List<Expense> result = expenseService.getAllExpenses();

        assertEquals(2, result.size());
        verify(expenseRepository, times(1)).findAll();
    }

    @Test
    void testGetExpenseById_Found() {
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));

        Expense result = expenseService.getExpenseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetExpenseById_NotFound() {
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> {
            expenseService.getExpenseById(99L);
        });
    }

    @Test
    void testUpdateExpense() {
        Expense updatedDetails = new Expense(null, "Groceries Updated", 1800.0, "Food", LocalDate.now());

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense));
        when(expenseRepository.save(any(Expense.class))).thenReturn(expense);

        Expense result = expenseService.updateExpense(1L, updatedDetails);

        assertEquals("Groceries Updated", result.getDescription());
        assertEquals(1800.0, result.getAmount());
    }

    @Test
    void testDeleteExpense_Success() {
        when(expenseRepository.existsById(1L)).thenReturn(true);
        doNothing().when(expenseRepository).deleteById(1L);

        expenseService.deleteExpense(1L);

        verify(expenseRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteExpense_NotFound() {
        when(expenseRepository.existsById(99L)).thenReturn(false);

        assertThrows(NoSuchElementException.class, () -> {
            expenseService.deleteExpense(99L);
        });

        verify(expenseRepository, never()).deleteById(anyLong());
    }
}