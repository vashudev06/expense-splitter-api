package com.final_year.final_year.service;

import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.ExpenseSplit;

import java.util.List;

public interface ExpenseSplitService {

    void createSplits(Expense expense);
    void deleteByExpenseId(Long expenseId);
}
