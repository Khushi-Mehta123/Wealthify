package com.example.wealthify.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Data
@Table(name = "expense")

public class ExpenseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private UserModel user;

    @ManyToOne
    @JoinColumn(name = "expense_type_id", referencedColumnName = "id")
    private ExpenseTypeModel expenseTypeId;

    private double amount;

    private Date expense_date;
    private Boolean is_debit = true;

    private Boolean is_active = false;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreationTimestamp
    @Column(updatable = false)
    private Date created_at;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @UpdateTimestamp
    private Date updated_at;

//    @Enumerated(EnumType.STRING)
//    private ExpenseType expenseType;

//    public enum ExpenseType {
//        CR,
//        DB
//    }

}
