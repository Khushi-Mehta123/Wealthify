package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.models.InvestmentModel;
import com.example.wealthify.models.InvestmentTypeModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.AssetCategoriesRepo;
import com.example.wealthify.repository.InvestmentRepo;
import com.example.wealthify.repository.InvestmentTypeRepo;
import com.example.wealthify.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvestmentService {

    @Autowired
    private InvestmentRepo investmentRepo;

    @Autowired
    private AssetCategoriesRepo assetCategoriesRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public InvestmentModel addInvestment(InvestmentModel investmentData) {
        AssetCategories assetData = getAssetsData(investmentData);
        investmentData.setAsset(assetData);

        UserModel userData = getUserData(investmentData);
        investmentData.setUser(userData);
        return investmentRepo.save(investmentData);

    }

    public List<InvestmentModel> getAllInvestments() {
//        return investmentRepo.findAll().stream().filter(investment -> investment.getIs_active()).toList();
       return investmentRepo.findAll();
    }

    public InvestmentModel updateInvestment(int id, InvestmentModel investmentData) {
        InvestmentModel existingInvestment = getInvestmentData(id);
        AssetCategories assetCategories = getAssetsData(investmentData);

        UserModel userData = getUserData(investmentData);

        existingInvestment.setAsset(assetCategories);
        existingInvestment.setInvested_amount(investmentData.getInvested_amount());
        existingInvestment.setCurrent_amount(investmentData.getCurrent_amount());
        existingInvestment.setUser(userData);

        return investmentRepo.save(existingInvestment);
    }

    public ApiMessageResponse deleteInvestment(int id) {
        InvestmentModel existingInvestment = getInvestmentData(id);
//        investmentRepo.delete(existingInvestment);
        existingInvestment.setIs_active(false);
        return new ApiMessageResponse(true, responseMessage.getDELETED());

    }

    public InvestmentModel getInvestmentData(int id) {
        return investmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Investment with id " + id + " not found"));
    }

    private AssetCategories getAssetsData(InvestmentModel investmentData) {
        if (investmentData.getAsset() == null) {
            throw new ResourceNotFoundException("Asset type is required");
        }

        int investmentTypeId = investmentData.getAsset().getId();
        return assetCategoriesRepo.findById(investmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset type with id " + investmentTypeId + " not found"));

    }

    private UserModel getUserData(InvestmentModel investmentData) {
        if (investmentData.getUser() == null) {
            throw new ResourceNotFoundException("User type is required");
        }
        int investmentTypeId = investmentData.getUser().getId();
        return userRepo.findById(investmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("User type with id " + investmentTypeId + " not found"));
    }
}
