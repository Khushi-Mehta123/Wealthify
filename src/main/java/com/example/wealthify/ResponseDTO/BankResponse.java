package com.example.wealthify.ResponseDTO;

import lombok.Data;

import java.util.Date;

@Data
public class BankResponse {

    private Integer id;
    private String bank_name;
    private double amount;
    private Boolean is_active;
    private Date created_at;
    private Date updated_at;

}
