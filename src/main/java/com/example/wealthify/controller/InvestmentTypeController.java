package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.InvestmentTypeModel;
import com.example.wealthify.services.InvestmentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/investment-types")
public class InvestmentTypeController {

    @Autowired
    private InvestmentTypeService investmentTypeService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<InvestmentTypeModel>> addInvestmentType(@RequestBody InvestmentTypeModel investmentTypeModel) {
        InvestmentTypeModel investmentData = investmentTypeService.addInvestmentType(investmentTypeModel);
        ApiResponse<InvestmentTypeModel> response = new ApiResponse<>(true, investmentData, responseMessage.getCREATED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InvestmentTypeModel>> getInvestmentType(@PathVariable int id) {
        InvestmentTypeModel investmentTypeData = investmentTypeService.getInvestmentType(id);
        ApiResponse<InvestmentTypeModel> response = new ApiResponse<>(true, investmentTypeData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<InvestmentTypeModel>>> getAllInvestmentTypes() {
        List<InvestmentTypeModel> investmentTypeData = investmentTypeService.getAllInvestmentTypes();
        ApiResponse<List<InvestmentTypeModel>> response = new ApiResponse<>(true, investmentTypeData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InvestmentTypeModel>> updateInvestmentType(@PathVariable int id, @RequestBody InvestmentTypeModel investmentTypeModel) {
        InvestmentTypeModel updatedType = investmentTypeService.updateInvestmentType(id, investmentTypeModel);
        ApiResponse<InvestmentTypeModel> response = new ApiResponse<>(true, updatedType, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteInvestmentType(@PathVariable int id) {
        ApiMessageResponse response = investmentTypeService.deleteInvestmentType(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
