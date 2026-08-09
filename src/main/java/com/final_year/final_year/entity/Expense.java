    package com.final_year.final_year.entity;

    import jakarta.persistence.*;
    import lombok.Data;

    import java.time.LocalDateTime;

    @Entity
    @Data
    public class Expense {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long    id;
        private String  description;
        private double    amount;
        private String category;
        private LocalDateTime createdAt=LocalDateTime.now();;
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


        public void setPaidby(User paidby) {
            this.paidby = paidby;
        }
    }
