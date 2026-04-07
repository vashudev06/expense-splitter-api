package com.final_year.final_year.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long    id;
    private String  paidfor;
    private double    amount;
    @ManyToOne
    private Room group;
    @ManyToOne
    private User paidby;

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

    public Room getGroup() {
        return group;
    }

    public void setGroup(Room group) {
        this.group = group;
    }

    public User getPaidby() {
        return paidby;
    }


    public void setPaidfor(String paidfor) {
        this.paidfor = paidfor;
    }

    public String getPaidfor() {
        return paidfor;
    }

    public void setPaidby(User paidby) {
        this.paidby = paidby;
    }
}
