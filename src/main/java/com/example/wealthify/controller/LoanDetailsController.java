package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.LoanDetailsModel;
import com.example.wealthify.services.LoanDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loan-details")
public class LoanDetailsController {

    @Autowired
    private LoanDetailsService loanDetailsService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<LoanDetailsModel>> addLoanDetails(@RequestBody LoanDetailsModel loanDetailsModel) {
        LoanDetailsModel loanDetails = loanDetailsService.addLoanDetails(loanDetailsModel);
        ApiResponse<LoanDetailsModel> response = new ApiResponse<>(true, loanDetails, responseMessage.getCREATED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LoanDetailsModel>> getLoanDetails(@PathVariable int id) {
        LoanDetailsModel loanDetails = loanDetailsService.getLoanDetails(id);
        ApiResponse<LoanDetailsModel> response = new ApiResponse<>(true, loanDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<LoanDetailsModel>>> getAllLoanDetails() {
        List<LoanDetailsModel> loanDetails = loanDetailsService.getAllLoanDetails();
        ApiResponse<List<LoanDetailsModel>> response = new ApiResponse<>(true, loanDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LoanDetailsModel>> updateLoanDetails(@PathVariable int id,
                                                                           @RequestBody LoanDetailsModel loanDetailsModel) {
        LoanDetailsModel updated = loanDetailsService.updateLoanDetails(id, loanDetailsModel);
        ApiResponse<LoanDetailsModel> response = new ApiResponse<>(true, updated, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteLoanDetails(@PathVariable int id) {
        ApiMessageResponse response = loanDetailsService.deleteLoanDetails(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
