package com.example.wealthify.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Data
@Table(name = "loan_details")
public class LoanDetailsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private UserModel user;

    private enum LoanType {
        HOME_LOAN,
        PERSONAL_LOAN,
        EDUCATION_LOAN,
        Car_LOAN,
        OTHER
    }

    @Enumerated(EnumType.STRING)
    private LoanType loan_type;

    @ManyToOne
    @JoinColumn(name = "bank_id", referencedColumnName = "id")
    private BankDetailsModel bankData;

    private double principal_amount;
    private double current_amount;
    private double interest_amount;

    private double interest_rate;

    private Boolean is_active = true;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @CreationTimestamp
    @Column(updatable = false)
    private Date created_at;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @UpdateTimestamp
    private Date updated_at;
}
