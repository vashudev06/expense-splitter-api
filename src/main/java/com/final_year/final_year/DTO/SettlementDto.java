package com.final_year.final_year.DTO;

import lombok.Data;

@Data
public class SettlementDto {
    private Long fromUser;
    private Long toUser;
    private double amount;

    public SettlementDto(Long fromUser, Long toUser, double amount) {
        this.fromUser = fromUser;
        this.toUser = toUser;
        this.amount = amount;
    }

    public Long getFromUser() {
        return fromUser;
    }

    public Long getToUser() {
        return toUser;
    }

    public double getAmount() {
        return amount;
    }
}
