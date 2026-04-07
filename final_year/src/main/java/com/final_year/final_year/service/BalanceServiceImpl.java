package com.final_year.final_year.service;

import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.ExpenseSplit;
import com.final_year.final_year.repository.ExpenseRepository;
import com.final_year.final_year.repository.ExpensesplitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BalanceServiceImpl implements BalanceService {
    @Autowired
    private ExpensesplitRepository expensesplitRepository;
    @Autowired
    private ExpenseRepository expenseRepository;
    @Override
    public Map<Long, Double> calculateBalance(long groupId) {
        List<Expense> expenses = expenseRepository.findByGroupId(groupId);
        Map<Long, Double> balance = new HashMap<>();

        for (Expense expense : expenses) {

            Long payerId = expense.getPaidby().getId();
            double amount = expense.getAmount();

            balance.put(payerId,
                    balance.getOrDefault(payerId, 0.0) + amount);
        }

        List<ExpenseSplit> splits = expensesplitRepository.findAll();

        for (ExpenseSplit split : splits) {

            if (split.getExpense().getGroup().getId() == groupId) {

                Long userId = split.getUser().getId();
                double share = split.getShareamount();

                balance.put(userId,
                        balance.getOrDefault(userId, 0.0) - share);
            }
        }

        return balance;
    }
}
