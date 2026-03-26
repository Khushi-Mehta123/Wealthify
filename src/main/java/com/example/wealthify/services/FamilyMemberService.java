package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.FamilyMemberModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.BankDetailsRepo;
import com.example.wealthify.repository.FamilyMemberRepo;
import com.example.wealthify.repository.InvestmentTypeRepo;
import com.example.wealthify.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class FamilyMemberService {

    @Autowired
    private FamilyMemberRepo familyMemberRepo;

    @Autowired
    private InvestmentTypeRepo investmentTypeRepo;

    @Autowired
    private BankDetailsRepo bankDetailsRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public FamilyMemberModel addFamilyMember(FamilyMemberModel familyMember, Integer userId, String userEmail) {
        if (userId == null || userEmail == null || userEmail.isBlank()) {
            throw new IllegalArgumentException("Authenticated user details are missing in token");
        }

        UserModel authUser = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + userId + " not found"));

        if (!userEmail.equalsIgnoreCase(authUser.getEmail())) {
            throw new IllegalArgumentException("Token user id/email mismatch");
        }

        if(authUser.getIs_family_head() == true){
            familyMember.setPrimary_member(authUser);
//            throw new IllegalArgumentException("Authenticated user is not a family head");
        }else{
            familyMember.setSecondary_member(authUser);
        }


        if (familyMember.getIs_active() == null) {
            familyMember.setIs_active(true);
        }
        return familyMemberRepo.save(familyMember);
    }

    public List<FamilyMemberModel> getAllFamilyMember() {
        return familyMemberRepo.findAll();
    }

    public FamilyMemberModel getFamilyMemberData(int id) {
        return familyMemberRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Family member with id " + id + " not found"));

    }

    public FamilyMemberModel updateFamilyMember(int id, FamilyMemberModel familyMember) {
        FamilyMemberModel familyData = getFamilyMemberData(id);
//        familyData.setName(familyMember.getName());
        return familyMemberRepo.save(familyData);

    }

    public ApiMessageResponse deleteFamilyMember(int id) {
        FamilyMemberModel familyData = getFamilyMemberData(id);

        if(familyData.primary_member.getIs_family_head() == true){
            throw new IllegalArgumentException("Cannot delete family head. Please assign another family head before deleting.");
        }

//        familyMemberRepo.delete(familyData);
        familyData.setIs_active(false);
        familyMemberRepo.save(familyData);
        return new ApiMessageResponse(true, responseMessage.getDELETED());

    }
}
