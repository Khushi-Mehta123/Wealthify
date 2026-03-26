package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.InvestmentModel;
import com.example.wealthify.services.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/investments")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<InvestmentModel>> addInvestment(@RequestBody InvestmentModel investmentData) {

        InvestmentModel addInvestmentData = investmentService.addInvestment(investmentData);
        ApiResponse<InvestmentModel> response = new ApiResponse<>(true, addInvestmentData, responseMessage.getCREATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping({"/{id}"})
    public ResponseEntity<ApiResponse<InvestmentModel>> getInvestmentById(@PathVariable int id) {
        InvestmentModel getInvestmentData = investmentService.getInvestmentData(id);
        ApiResponse<InvestmentModel> response = new ApiResponse<>(true, getInvestmentData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<InvestmentModel>>> getAllInvestments() {
        List<InvestmentModel> investmentData = investmentService.getAllInvestments();
        ApiResponse<List<InvestmentModel>> response = new ApiResponse<>(true, investmentData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InvestmentModel>> updateInvestment(@PathVariable int id, @RequestBody InvestmentModel investmentData) {
        InvestmentModel updatedData = investmentService.updateInvestment(id, investmentData);
        ApiResponse<InvestmentModel> response = new ApiResponse<>(true, updatedData, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteInvestment(@PathVariable int id) {
        ApiMessageResponse response = investmentService.deleteInvestment(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
