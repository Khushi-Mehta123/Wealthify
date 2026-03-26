package com.example.wealthify.Responses;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ApiMessageResponse {
    private boolean success;
    private String message;
    private List<String> errors;

    public ApiMessageResponse(boolean success, List<String> errors, String message) {
        this.success = success;
        this.errors = errors;
        this.message = message;
    }

    public ApiMessageResponse(boolean success,  String message) {
        this.success = success;
        this.message = message;
    }
}
