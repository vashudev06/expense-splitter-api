package com.final_year.final_year.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExpenseDto {
    private long id;
    private String description;
    private LocalDateTime createdAt;
    private String category;
    private double amount;
    private long groupId;
    private long userId;
}
