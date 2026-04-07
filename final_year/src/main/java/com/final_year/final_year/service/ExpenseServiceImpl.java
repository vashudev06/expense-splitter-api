package com.final_year.final_year.service;

import com.final_year.final_year.DTO.ExpenseDto;
import com.final_year.final_year.entity.Expense;
import com.final_year.final_year.entity.Room;
import com.final_year.final_year.entity.GroupMember;
import com.final_year.final_year.entity.User;
import com.final_year.final_year.repository.ExpenseRepository;
import com.final_year.final_year.repository.GroupMemberRepository;
import com.final_year.final_year.repository.GroupRepository;
import com.final_year.final_year.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GroupMemberRepository groupMemberRepository;
    @Autowired
    private ExpenseSplitService expenseSplitService;
    @Override
    public Expense create(ExpenseDto dto) {
        Room group=groupRepository.findById(dto.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found"));
        User user=userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        GroupMember existing=groupMemberRepository.findByGroupIdAndUserId(dto.getGroupId(), dto.getUserId());
        if (existing == null) {
            throw new RuntimeException("GroupMember not found");

        }
        Expense expense=new Expense();
        expense.setAmount(dto.getAmount());
        expense.setPaidfor(dto.getPaidfor());
        expense.setGroup(group);
        expense.setPaidby(user);
        Expense saved=expenseRepository.save(expense);
        expenseSplitService.createSplits(saved);
        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getexpensebygroupId(Long groupId) {
        try{
            groupRepository.findById(groupId)
                    .orElseThrow(() -> new RuntimeException("Group not found"));

            return expenseRepository.findByGroupId(groupId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Expense readById(Long id) {
        try {
            return expenseRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Expense not found"));
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteExpense(Long id) {
        try {
            Expense expense=expenseRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Expense not found"));

                expenseRepository.delete(expense);
                return true;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Expense update(ExpenseDto dto) {
        try{
            Room group=groupRepository.findById(dto.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found"));
            Expense expense=expenseRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Expense not found"));
            if(expense!=null) {
                if(dto.getAmount()!= expense.getAmount()){
                    expense.setAmount(dto.getAmount());
                }
                if(dto.getPaidfor()!=null){
                    expense.setPaidfor(dto.getPaidfor());
                }
                if(group!=null) {
                    expense.setGroup(group);
                }
                return expenseRepository.save(expense);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
