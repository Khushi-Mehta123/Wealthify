package com.example.wealthify.ResponseDTO;

import lombok.Data;

import java.util.Date;

@Data
public class InvestmentResponse {

    private Integer id;
    private Integer asset_id;
    private Double investment_amount;
    private Double current_amount;
    private Boolean is_active;
    private Date created_at;
    private Date updated_at;
    private String asset_name;
}
