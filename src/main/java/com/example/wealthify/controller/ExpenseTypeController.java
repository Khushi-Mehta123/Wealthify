package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.ExpenseTypeModel;
import com.example.wealthify.services.ExpenseTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expense-types")
public class ExpenseTypeController {

    @Autowired
    private ExpenseTypeService expenseTypeService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<ExpenseTypeModel>> addExpenseType(@RequestBody ExpenseTypeModel expenseTypeModel) {

        ExpenseTypeModel expenseTypeData = expenseTypeService.createExpenseType(expenseTypeModel);
        ApiResponse<ExpenseTypeModel> response = new ApiResponse<>(true,expenseTypeData, responseMessage.getCREATED());

        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseTypeModel>> updateExpenseType(@PathVariable int id, @RequestBody ExpenseTypeModel expenseTypeModel) {
        ExpenseTypeModel updatedExpenseTypeData = expenseTypeService.updateExpenseType(id,expenseTypeModel);
        ApiResponse<ExpenseTypeModel> response = new ApiResponse<>(true,updatedExpenseTypeData, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExpenseTypeModel>> getExpenseType(@PathVariable int id) {
        ExpenseTypeModel expenseTypeData = expenseTypeService.getExpenseType(id);
        ApiResponse<ExpenseTypeModel> response = new ApiResponse<>(true, expenseTypeData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<ExpenseTypeModel>>> getAllExpenseTypes() {
        List<ExpenseTypeModel> expenseTypeData = expenseTypeService.getAllExpenseTypes();
        ApiResponse<List<ExpenseTypeModel>> response = new ApiResponse<>(true, expenseTypeData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteExpenseType(@PathVariable int id) {
        ApiMessageResponse response = expenseTypeService.deleteExpenseType(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
