package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.models.FamilyMemberModel;
import com.example.wealthify.models.InvestmentTypeModel;
import com.example.wealthify.repository.AssetCategoriesRepo;
import com.example.wealthify.repository.FamilyMemberRepo;
import com.example.wealthify.repository.InvestmentRepo;
import com.example.wealthify.repository.InvestmentTypeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class InvestmentTypeService {

    @Autowired
    private InvestmentTypeRepo investmentTypeRepo;

    @Autowired
    private AssetCategoriesRepo assetCategoriesRepo;

    @Autowired
    private FamilyMemberRepo familyMemberRepo;

    @Autowired
    private InvestmentRepo investmentRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public InvestmentTypeModel addInvestmentType(InvestmentTypeModel investmentTypeModel) {
        AssetCategories assetCategories = getAssetCategory(investmentTypeModel.getAssetCategories().getId());
        FamilyMemberModel familyMemberModel = getFamilyMember(investmentTypeModel.getFamilyMemberModel().getId());

        investmentTypeModel.setAssetCategories(assetCategories);
        investmentTypeModel.setFamilyMemberModel(familyMemberModel);
        return investmentTypeRepo.save(investmentTypeModel);
    }

    public InvestmentTypeModel getInvestmentType(int id) {
        return investmentTypeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Investment type with id " + id + " not found"));
    }

    public List<InvestmentTypeModel> getAllInvestmentTypes() {
        return investmentTypeRepo.findAll();
    }

    public InvestmentTypeModel updateInvestmentType(int id, InvestmentTypeModel investmentTypeModel) {
        InvestmentTypeModel existingInvestmentType = getInvestmentType(id);

        AssetCategories assetCategories = getAssetCategory(investmentTypeModel.getAssetCategories().getId());
        FamilyMemberModel familyMemberModel = getFamilyMember(investmentTypeModel.getFamilyMemberModel().getId());

        existingInvestmentType.setAssetCategories(assetCategories);
        existingInvestmentType.setFamilyMemberModel(familyMemberModel);
        return investmentTypeRepo.save(existingInvestmentType);
    }

    public ApiMessageResponse deleteInvestmentType(int id) {
        InvestmentTypeModel existingInvestmentType = getInvestmentType(id);

//        if (investmentRepo.existsByInvestmentType(existingInvestmentType)) {
//            return new ApiMessageResponse(
//                    false,
//                    Collections.singletonList("Cannot delete investment type id " + id + " because it is used in investment records"),
//                    "Delete blocked"
//            );
//        }

        investmentTypeRepo.delete(existingInvestmentType);
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }

    private AssetCategories getAssetCategory(int id) {
        return assetCategoriesRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset category with id " + id + " not found"));
    }

    private FamilyMemberModel getFamilyMember(int id) {
        return familyMemberRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Family member with id " + id + " not found"));

    }
}
