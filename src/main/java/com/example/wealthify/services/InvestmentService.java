package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.RequestDTO.InvestmentRequestDTO;
import com.example.wealthify.ResponseDTO.InvestmentResponse;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.models.InvestmentModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.AssetCategoriesRepo;
import com.example.wealthify.repository.InvestmentRepo;
import com.example.wealthify.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public InvestmentResponse addInvestment(InvestmentRequestDTO investmentData, Integer user_id) {
        AssetCategories assetData = getAssetsData(investmentData.getAsset_id());

        InvestmentModel investmentModel = new InvestmentModel();
        investmentModel.setInvested_amount(investmentData.getInvested_amount());
        investmentModel.setCurrent_amount(investmentData.getCurrent_amount());
        investmentModel.setAsset(assetData);


        UserModel userData = getUserData(user_id);
        investmentModel.setUser(userData);

        investmentRepo.save(investmentModel);

        InvestmentResponse response = new InvestmentResponse();

        response.setAsset_id(assetData.getId());
        response.setId(investmentModel.getId());
        response.setInvestment_amount(investmentData.getInvested_amount());
        response.setCurrent_amount(investmentData.getCurrent_amount());
        response.setCreated_at(investmentModel.getCreated_at());
        response.setIs_active(investmentModel.getIs_active());
        response.setAsset_name(assetData.getAsset_name());
        response.setUpdated_at(investmentModel.getUpdated_at());

        return response;

    }

    public List<InvestmentResponse> getAllInvestments() {
//        return investmentRepo.findAll().stream().filter(investment -> investment.getIs_active()).toList();

        List<InvestmentModel> investmentModels = investmentRepo.findAll();

        List<InvestmentResponse> responsesList  = new ArrayList<>();

        for(InvestmentModel investmentModel : investmentModels) {

            InvestmentResponse response = new InvestmentResponse();
            response.setId(investmentModel.getId());
            response.setCurrent_amount(investmentModel.getCurrent_amount());
            response.setAsset_id(investmentModel.getAsset().getId());
            response.setInvestment_amount(investmentModel.getInvested_amount());
            response.setCreated_at(investmentModel.getCreated_at());
            response.setIs_active(investmentModel.getIs_active());
            response.setAsset_name(investmentModel.getAsset().getAsset_name());
            response.setUpdated_at(investmentModel.getUpdated_at());

            responsesList.add(response);
        }

        return responsesList;
    }

    public InvestmentResponse updateInvestment(int id, InvestmentRequestDTO investmentData) {
        InvestmentModel existingInvestment = investmentRepo.findById(id).get();
        AssetCategories assetCategories = getAssetsData(investmentData.getAsset_id());

        existingInvestment.setAsset(assetCategories);
        existingInvestment.setInvested_amount(investmentData.getInvested_amount());
        existingInvestment.setCurrent_amount(investmentData.getCurrent_amount());

        investmentRepo.save(existingInvestment);

        InvestmentResponse response = new InvestmentResponse();

        response.setAsset_id(assetCategories.getId());
        response.setId(assetCategories.getId());
        response.setInvestment_amount(investmentData.getInvested_amount());
        response.setCurrent_amount(investmentData.getCurrent_amount());
        response.setCreated_at(existingInvestment.getCreated_at());
        response.setIs_active(existingInvestment.getIs_active());
        response.setAsset_name(existingInvestment.getAsset().getAsset_name());
        response.setUpdated_at(existingInvestment.getUpdated_at());

        return response;
    }

    public ApiMessageResponse deleteInvestment(int id) {
        InvestmentModel existingInvestment = investmentRepo.findById(id).get();
//        investmentRepo.delete(existingInvestment);
        existingInvestment.setIs_active(false);
        investmentRepo.save(existingInvestment);
        return new ApiMessageResponse(true, responseMessage.getDELETED());

    }

    public InvestmentResponse getInvestmentData(int id) {
        InvestmentModel investmentModel = investmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Investment with id " + id + " not found"));

        InvestmentResponse response = new InvestmentResponse();
        response.setInvestment_amount(investmentModel.getInvested_amount());
        response.setCurrent_amount(investmentModel.getCurrent_amount());
        response.setAsset_id(investmentModel.getAsset().getId());
        response.setCreated_at(investmentModel.getCreated_at());
        response.setIs_active(investmentModel.getIs_active());
        response.setId(investmentModel.getId());
        response.setAsset_name(investmentModel.getAsset().getAsset_name());
        response.setUpdated_at(investmentModel.getUpdated_at());

        return response;
    }

    private AssetCategories getAssetsData(Integer asset_id) {
        if (asset_id == null) {
            throw new ResourceNotFoundException("Asset type is required");
        }

        int investmentTypeId = asset_id;
        return assetCategoriesRepo.findById(investmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset type with id " + investmentTypeId + " not found"));

    }

    private UserModel getUserData(Integer user_id) {
        if (user_id == null) {
            throw new ResourceNotFoundException("User type is required");
        }
        int investmentTypeId = user_id;
        return userRepo.findById(investmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("User type with id " + investmentTypeId + " not found"));
    }
}
