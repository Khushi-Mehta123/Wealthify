package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.BankDetailsModel;
import com.example.wealthify.services.BankDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank-details")
public class BankDetailsController {

    @Autowired
    private BankDetailsService bankDetailsService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<BankDetailsModel>> addBankDetails(@RequestBody BankDetailsModel bankDetailsModel) {
        BankDetailsModel bankDetails = bankDetailsService.addBankDetails(bankDetailsModel);
        ApiResponse<BankDetailsModel> response = new ApiResponse<>(true, bankDetails, responseMessage.getCREATED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BankDetailsModel>> getBankDetails(@PathVariable int id) {
        BankDetailsModel bankDetails = bankDetailsService.getBankDetails(id);
        ApiResponse<BankDetailsModel> response = new ApiResponse<>(true, bankDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<BankDetailsModel>>> getAllBankDetails() {
        List<BankDetailsModel> bankDetails = bankDetailsService.getAllBankDetails();
        ApiResponse<List<BankDetailsModel>> response = new ApiResponse<>(true, bankDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BankDetailsModel>> updateBankDetails(@PathVariable int id,
                                                                           @RequestBody BankDetailsModel bankDetailsModel) {
        BankDetailsModel updatedBankDetails = bankDetailsService.updateBankDetails(id, bankDetailsModel);
        ApiResponse<BankDetailsModel> response = new ApiResponse<>(true, updatedBankDetails, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteBankDetails(@PathVariable int id) {
        ApiMessageResponse response = bankDetailsService.deleteBankDetails(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
