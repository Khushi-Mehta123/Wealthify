package com.example.wealthify.RequestDTO;

import lombok.Data;

@Data
public class InvestmentRequestDTO {
    private Integer asset_id;
    private Double invested_amount;
    private Double current_amount;
}
