package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.repository.AssetCategoriesRepo;
import com.example.wealthify.repository.InvestmentTypeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class AssetCategoriesService {
    @Autowired
    private AssetCategoriesRepo assetCategoriesRepo;

    @Autowired
    private ResponseMessage responseMessage;


    public AssetCategories addAssetCategory(AssetCategories assetCategories) {
        return assetCategoriesRepo.save(assetCategories);
    }

    public AssetCategories getAssetCatgory(int id) {
       return assetCategoriesRepo.findById(id)
               .orElseThrow(() -> new ResourceNotFoundException("Asset categories with id " + id + " not found"));
    }

    public List<AssetCategories> getAllAssetCategory(){
        return assetCategoriesRepo.findAll();

    }

    public AssetCategories updateAssetCategory(AssetCategories assetCategories, int id) {
        AssetCategories updatedData = assetCategoriesRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset categories with id " + id + " not found"));
        updatedData.setAsset_name(assetCategories.getAsset_name());
        assetCategoriesRepo.save(updatedData);

        return updatedData;
    }

    public ApiMessageResponse deleteAssetCategory(int id) {
        AssetCategories assetCategories = assetCategoriesRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset categories with id " + id + " not found"));


//        assetCategoriesRepo.delete(assetCategories);
        assetCategories.setIs_active(false);
        assetCategoriesRepo.save(assetCategories);
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }
}
