package com.example.wealthify.RequestDTO;

import lombok.Data;

import java.util.Date;

@Data
public class ExpenseRequestDTO {
    private Integer expense_type_id;
    private Double amount;
    private Date expense_date;
    private Boolean is_debit;
}
