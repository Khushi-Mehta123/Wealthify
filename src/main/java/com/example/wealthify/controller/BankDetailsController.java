package com.example.wealthify.controller;

import com.example.wealthify.ResponseDTO.BankResponse;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.BankDetailsModel;
import com.example.wealthify.services.BankDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bank-details")
public class BankDetailsController {

    @Autowired
    private BankDetailsService bankDetailsService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<BankResponse>> addBankDetails(@RequestBody BankDetailsModel bankDetailsModel, Authentication authentication) {

        Integer user_id = null;
        if(authentication != null && authentication.getDetails() instanceof Map<?,?> details) {
            Object idObj = details.get("id");
            if (idObj instanceof Number number) {
                user_id = number.intValue();
            } else if (idObj != null) {
                user_id = Integer.parseInt(idObj.toString());
            }
        }

        BankResponse bankDetails = bankDetailsService.addBankDetails(bankDetailsModel,user_id);
        ApiResponse<BankResponse> response = new ApiResponse<>(true, bankDetails, responseMessage.getCREATED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BankResponse>> getBankDetails(@PathVariable int id) {
        BankResponse bankDetails = bankDetailsService.getBankDetails(id);
        ApiResponse<BankResponse> response = new ApiResponse<>(true, bankDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<BankResponse>>> getAllBankDetails() {
        List<BankResponse> bankDetails = bankDetailsService.getAllBankDetails();
        ApiResponse<List<BankResponse>> response = new ApiResponse<>(true, bankDetails, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BankResponse>> updateBankDetails(@PathVariable int id,
                                                                           @RequestBody BankDetailsModel bankDetailsModel) {
        BankResponse updatedBankDetails = bankDetailsService.updateBankDetails(id, bankDetailsModel);
        ApiResponse<BankResponse> response = new ApiResponse<>(true, updatedBankDetails, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteBankDetails(@PathVariable int id) {
        ApiMessageResponse response = bankDetailsService.deleteBankDetails(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
