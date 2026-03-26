package com.example.wealthify.controller;

import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ApiResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.FamilyMemberModel;
import com.example.wealthify.services.FamilyMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/members")
public class FamilyMemberController {

    @Autowired
    private FamilyMemberService familyMemberService;

    @Autowired
    private ResponseMessage responseMessage;

    @PostMapping("/")
    public ResponseEntity<ApiResponse<FamilyMemberModel>> addFamilyMember(@RequestBody FamilyMemberModel familyMember, Authentication authentication) {
        Integer userId = null;
        String userEmail = authentication != null ? authentication.getName() : null;

        if (authentication != null && authentication.getDetails() instanceof Map<?, ?> details) {
            Object idObj = details.get("id");
            if (idObj instanceof Number number) {
                userId = number.intValue();
            } else if (idObj != null) {
                userId = Integer.parseInt(idObj.toString());
            }

            Object emailObj = details.get("email");
            if (emailObj != null) {
                userEmail = emailObj.toString();
            }
        }

        FamilyMemberModel familyData = familyMemberService.addFamilyMember(familyMember, userId, userEmail);
        ApiResponse<FamilyMemberModel> response = new ApiResponse<>(true,familyData,responseMessage.getCREATED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<FamilyMemberModel>>> getAllFamilyMembers() {
        List<FamilyMemberModel> familyData = familyMemberService.getAllFamilyMember();
        ApiResponse<List<FamilyMemberModel>> response= new ApiResponse<>(true, familyData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FamilyMemberModel>> getFamilyMember(@PathVariable int id) {
        FamilyMemberModel familymamberData = familyMemberService.getFamilyMemberData(id);
        ApiResponse<FamilyMemberModel> response= new ApiResponse<>(true, familymamberData, responseMessage.getFETCHED());
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FamilyMemberModel>> updateFamilyMember(@PathVariable int id, @RequestBody FamilyMemberModel familyMember) {
        FamilyMemberModel updateMemberData = familyMemberService.updateFamilyMember(id,familyMember);
        ApiResponse<FamilyMemberModel> response= new ApiResponse<>(true,updateMemberData,responseMessage.getUPDATED());
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiMessageResponse> deleteFamilyMember(@PathVariable int id) {
        ApiMessageResponse response = familyMemberService.deleteFamilyMember(id);
        HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.CONFLICT;
        return new ResponseEntity<>(response, status);
    }
}
