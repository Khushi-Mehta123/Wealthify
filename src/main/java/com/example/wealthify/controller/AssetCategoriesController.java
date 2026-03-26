package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.services.AssetCategoriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetCategoriesController {

    @Autowired
    private AssetCategoriesService assetCategoriesService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse> addAssetCategories(@RequestBody AssetCategories assetCategories) {
        AssetCategories assetCategory = assetCategoriesService.addAssetCategory(assetCategories);
        ApiResponse<AssetCategories> response = new ApiResponse<AssetCategories>
                (true, assetCategory, responseMessage.getCREATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getAssetCategory(@PathVariable int id) {
        AssetCategories getAssetCategory = assetCategoriesService.getAssetCatgory(id);
        ApiResponse<AssetCategories> response =
                new ApiResponse<>(true, getAssetCategory, responseMessage.getFETCHED());
       return ResponseEntity.ok(response);
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse> getAllAssetCategories() {
        List<AssetCategories> assetData = assetCategoriesService.getAllAssetCategory();
        ApiResponse<List<AssetCategories>> response = new ApiResponse<>(true, assetData, "");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateAssetCategory(@RequestBody AssetCategories assetCategories,
                                                 @PathVariable int id) {
        AssetCategories assetCategoriesData = assetCategoriesService.updateAssetCategory(assetCategories,id);
        ApiResponse<AssetCategories> response = new ApiResponse<>(true, assetCategoriesData, responseMessage.getUPDATED());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteAssetCategory(@PathVariable int id) {
        ApiMessageResponse response = assetCategoriesService.deleteAssetCategory(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);

    }

}
