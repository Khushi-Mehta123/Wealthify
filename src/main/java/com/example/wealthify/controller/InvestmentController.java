package com.example.wealthify.controller;

import com.example.wealthify.RequestDTO.InvestmentRequestDTO;
import com.example.wealthify.ResponseDTO.InvestmentResponse;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.InvestmentModel;
import com.example.wealthify.services.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/investments")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<InvestmentResponse>> addInvestment(@RequestBody InvestmentRequestDTO investmentData, Authentication authentication) {

        Integer user_id = null;
        if(authentication != null && authentication.getDetails() instanceof Map<?,?> details) {
            Object idObj = details.get("id");
            if (idObj instanceof Number number) {
                user_id = number.intValue();
            } else if (idObj != null) {
                user_id = Integer.parseInt(idObj.toString());
            }
        }

        InvestmentResponse addInvestmentData = investmentService.addInvestment(investmentData,user_id);
        ApiResponse<InvestmentResponse> response = new ApiResponse<>(true, addInvestmentData, responseMessage.getCREATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping({"/{id}"})
    public ResponseEntity<ApiResponse<InvestmentResponse>> getInvestmentById(@PathVariable int id) {
        InvestmentResponse getInvestmentData = investmentService.getInvestmentData(id);
        ApiResponse<InvestmentResponse> response = new ApiResponse<>(true, getInvestmentData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<InvestmentResponse>>> getAllInvestments() {
        List<InvestmentResponse> investmentData = investmentService.getAllInvestments();
        ApiResponse<List<InvestmentResponse>> response = new ApiResponse<>(true, investmentData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InvestmentResponse>> updateInvestment(@PathVariable int id, @RequestBody InvestmentRequestDTO InvestmentRequestDTO) {
        InvestmentResponse updatedData = investmentService.updateInvestment(id, InvestmentRequestDTO);
        ApiResponse<InvestmentResponse> response = new ApiResponse<>(true, updatedData, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteInvestment(@PathVariable int id) {
        ApiMessageResponse response = investmentService.deleteInvestment(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
