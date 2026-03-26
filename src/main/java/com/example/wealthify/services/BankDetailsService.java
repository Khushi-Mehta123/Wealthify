package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.BankDetailsModel;
import com.example.wealthify.models.FamilyMemberModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.BankDetailsRepo;
import com.example.wealthify.repository.FamilyMemberRepo;
import com.example.wealthify.repository.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankDetailsService {

    @Autowired
    private BankDetailsRepo bankDetailsRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public BankDetailsModel addBankDetails(BankDetailsModel bankDetailsModel) {
        //        FamilyMemberModel familyMember = getFamilyMember(bankDetailsModel.getUser().getId());
        UserModel userData = getUserData(bankDetailsModel.getUser().getId());
        bankDetailsModel.setUser(userData);
        return bankDetailsRepo.save(bankDetailsModel);
    }

    public BankDetailsModel getBankDetails(int id) {
        return bankDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bank details with id " + id + " not found"));
    }

    public List<BankDetailsModel> getAllBankDetails() {
        return bankDetailsRepo.findAll();
    }

    public BankDetailsModel updateBankDetails(int id, BankDetailsModel bankDetailsModel) {
        BankDetailsModel existingBankDetails = getBankDetails(id);

        UserModel userData = getUserData(bankDetailsModel.getUser().getId());

        existingBankDetails.setBank_name(bankDetailsModel.getBank_name());
        existingBankDetails.setAmount(bankDetailsModel.getAmount());
        existingBankDetails.setUser(userData);
        return bankDetailsRepo.save(existingBankDetails);
    }

    public ApiMessageResponse deleteBankDetails(int id) {
        BankDetailsModel existingBankDetails = getBankDetails(id);
//        bankDetailsRepo.delete(existingBankDetails);
        existingBankDetails.setIs_active(false);
        bankDetailsRepo.save(existingBankDetails);
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }

    private UserModel getUserData(int id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
    }
}

