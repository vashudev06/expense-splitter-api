package com.final_year.final_year.DTO;

import lombok.Data;

@Data
public class ExpenseDto {
    private long id;
    private String paidfor;
    private double amount;
    private long groupId;
    private long userId;
}
