package com.final_year.final_year.service;

import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.ExpenseSplit;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.repository.ExpensesplitRepository;
import com.final_year.final_year.repository.GroupMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseSplitServiceImpl implements ExpenseSplitService {
    @Autowired
    private ExpensesplitRepository expensesplitRepository;
    @Autowired
    private GroupMemberRepository groupMemberRepository;

    @Override
    public ExpenseSplit createSplits(Expense expense) {
        long groupId=expense.getGroup().getId();
        List<GroupMember> member=groupMemberRepository.findByGroupId(groupId);
        double amount=expense.getAmount();
        double share=amount/ member.size();
        for(GroupMember member1:member){
            ExpenseSplit split=new ExpenseSplit();
            split.setExpense(expense);
            split.setUser(member1.getUser());
            split.setAmount(amount);
            split.setShareamount(share);
            expensesplitRepository.save(split);
            return split;
        }
        return null;
    }


}
