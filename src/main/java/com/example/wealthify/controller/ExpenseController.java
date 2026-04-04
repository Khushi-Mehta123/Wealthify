package com.example.wealthify.controller;

import com.example.wealthify.RequestDTO.ExpenseRequestDTO;
import com.example.wealthify.ResponseDTO.ExpenseResponse;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.ExpenseModel;
import com.example.wealthify.services.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/expenses")

public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<ExpenseResponse>> addExpense(@RequestBody ExpenseRequestDTO expense, Authentication authentication) {
        Integer userId = null;
        if(authentication != null && authentication.getDetails() instanceof Map<?,?> details) {
            Object idObj = details.get("id");
            if (idObj instanceof Number number) {
                userId = number.intValue();
            } else if (idObj != null) {
                userId = Integer.parseInt(idObj.toString());
            }
        }
        ExpenseResponse expenseData = expenseService.addExpenseData(expense, userId);
        ApiResponse<ExpenseResponse> response = new ApiResponse<>(true, expenseData, responseMessage.getCREATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> getExpense(@PathVariable int id) {
        ExpenseResponse expenseData = expenseService.getExpenseData(id);
        ApiResponse<ExpenseResponse> response = new ApiResponse<>(true, expenseData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<ExpenseResponse>>> getAllExpenses() {
        List<ExpenseResponse> expenseData = expenseService.getAllExpenseData();
        ApiResponse<List<ExpenseResponse>> response = new ApiResponse<>(true, expenseData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseResponse>> updateExpense(@PathVariable int id, @RequestBody ExpenseModel expense) {
        ExpenseResponse expenseData = expenseService.updateExpenseData(id, expense);
        ApiResponse<ExpenseResponse> response = new ApiResponse<>(true, expenseData, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteExpense(@PathVariable int id) {
        ApiMessageResponse response = expenseService.deleteExpenseData(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
