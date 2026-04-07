package com.final_year.final_year.service;

import com.final_year.final_year.DTO.ExpenseDto;
import com.final_year.final_year.entity.Expense;

import java.util.List;

public interface ExpenseService {
    Expense create(ExpenseDto dto);
    List<Expense> getexpensebygroupId(Long groupId);
    Expense readById(Long id);
    boolean deleteExpense(Long id);
    Expense update(ExpenseDto dto);
}
