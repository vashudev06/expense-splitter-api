package com.final_year.final_year.service;

import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.ExpenseSplit;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.repository.ExpenseRepository;
import com.final_year.final_year.repository.ExpensesplitRepository;
import com.final_year.final_year.repository.GroupMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseSplitServiceImpl implements ExpenseSplitService {

    @Autowired
    private GroupMemberRepository groupMemberRepository;
    @Autowired
    private ExpensesplitRepository expenseSplitRepository;

    public void deleteByExpenseId(Long expenseId){

        List<ExpenseSplit> splits =
                expenseSplitRepository.findByExpenseId(expenseId);

        expenseSplitRepository.deleteAll(splits);
    }

    @Override
    public void createSplits(Expense expense) {
        long groupId=expense.getGroup().getId();
        List<GroupMember> member=groupMemberRepository.findByGroupId(groupId);
        double amount=expense.getAmount();
        double perPerson=amount/ member.size();
        for(GroupMember member1:member){
            ExpenseSplit split=new ExpenseSplit();
            split.setExpense(expense);
            split.setUser(member1.getUser());
            split.setAmountOwed(perPerson);
            expenseSplitRepository.save(split);

        }
    }


}
