package com.example.wealthify.RequestDTO;

import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class LoanRequestDTO {

    private enum LoanType {
        HOME_LOAN,
        PERSONAL_LOAN,
        EDUCATION_LOAN,
        Car_LOAN,
        OTHER
    }

    @Enumerated
    private LoanType loanType;
    private Double principal_amount;
    private Double interest_amount;
    private Double interest_rate;

}
