package com.final_year.final_year.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ExpenseSplit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long    id;
    private double amount;
    private Double shareamount;
    @ManyToOne
    private Expense expense;
    @ManyToOne
    private User user;



    public Expense getExpense() {
        return expense;
    }

    public void setExpense(Expense expense) {
        this.expense = expense;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }


    public Double getShareamount() {
        return shareamount;
    }

    public void setShareamount(Double shareamount) {
        this.shareamount = shareamount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
