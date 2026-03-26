package com.example.wealthify.Responses;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ApiResponse<T> {
    private boolean success = true;
    private T data;
    private String message = "";
    private List<String> errors = new ArrayList<>();


    public ApiResponse(boolean Success,T data, String message) {
        this.success = Success;
        this.data = data;
        this.message = message;
    }
}

