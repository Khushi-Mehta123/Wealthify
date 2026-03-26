package com.example.wealthify.ResponseDTO;

import lombok.Data;

import java.util.Date;

@Data
public class ExpenseResponseDTO {

    private Integer id;
    private Double amount;
    private Integer expense_type_id;
    private String expense_type_name;
    private Date expense_date;
    private Boolean is_debit;
    private Boolean is_active;
    private Date created_at;
    private Date updated_at;
//    private ExpenseTypeDTO expenseType;
//    private UserDTO user;
}
