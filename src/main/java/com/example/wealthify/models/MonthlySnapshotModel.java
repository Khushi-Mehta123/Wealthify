package com.example.wealthify.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "monthly_snapshot")

public class MonthlySnapshotModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private UserModel user;

    private Double expense_amount;
    private Double investment_invested_amount;
    private Double investment_current_amount;
    private Double loan_amount;
    private Double bank_amount;
    private Date snapshot_month_year;

}
