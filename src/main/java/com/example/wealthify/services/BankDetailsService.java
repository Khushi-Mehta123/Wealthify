package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.ResponseDTO.BankResponse;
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

import java.util.ArrayList;
import java.util.List;

@Service
public class BankDetailsService {

    @Autowired
    private BankDetailsRepo bankDetailsRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public BankResponse addBankDetails(BankDetailsModel bankDetailsModel, Integer user_id) {
        //        FamilyMemberModel familyMember = getFamilyMember(bankDetailsModel.getUser().getId());
        UserModel userData = getUserData(user_id);
        bankDetailsModel.setUser(userData);
        bankDetailsRepo.save(bankDetailsModel);

        BankResponse bankResponse = new BankResponse();
        bankResponse.setId(bankDetailsModel.getId());
        bankResponse.setBank_name(bankDetailsModel.getBank_name());
        bankResponse.setCreated_at(bankDetailsModel.getCreated_at());
        bankResponse.setAmount(bankDetailsModel.getAmount());
        bankResponse.setIs_active(bankDetailsModel.getIs_active());
        bankResponse.setUpdated_at(bankDetailsModel.getUpdated_at());

        return bankResponse;
    }

    public BankResponse getBankDetails(int id) {
        BankDetailsModel bankDetailsModel = bankDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bank details with id " + id + " not found"));

        BankResponse bankResponse = new BankResponse();
        bankResponse.setBank_name(bankDetailsModel.getBank_name());
        bankResponse.setCreated_at(bankDetailsModel.getCreated_at());
        bankResponse.setAmount(bankDetailsModel.getAmount());
        bankResponse.setIs_active(bankDetailsModel.getIs_active());
        bankResponse.setUpdated_at(bankDetailsModel.getUpdated_at());
        bankResponse.setId(bankDetailsModel.getId());
        return bankResponse;
    }

    public List<BankResponse> getAllBankDetails() {
        List<BankDetailsModel> bankDetailsData = bankDetailsRepo.findAll();
        List<BankResponse> bankResponses = new ArrayList<>();

        for (BankDetailsModel bankDetailsModel : bankDetailsData) {
            BankResponse bankResponse = new BankResponse();
            bankResponse.setBank_name(bankDetailsModel.getBank_name());
            bankResponse.setCreated_at(bankDetailsModel.getCreated_at());
            bankResponse.setAmount(bankDetailsModel.getAmount());
            bankResponse.setIs_active(bankDetailsModel.getIs_active());
            bankResponse.setUpdated_at(bankDetailsModel.getUpdated_at());
            bankResponse.setId(bankDetailsModel.getId());
            bankResponses.add(bankResponse);
        }
        return bankResponses;
    }

    public BankResponse updateBankDetails(int id, BankDetailsModel bankDetailsModel) {
        BankDetailsModel existingBankDetails = bankDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bank details with id " + id + " not found"));

        existingBankDetails.setBank_name(bankDetailsModel.getBank_name());
        existingBankDetails.setAmount(bankDetailsModel.getAmount());

        BankDetailsModel bankDetailsModel1 = bankDetailsRepo.save(existingBankDetails);

        BankResponse bankResponse = new BankResponse();
        bankResponse.setBank_name(bankDetailsModel.getBank_name());
        bankResponse.setCreated_at(existingBankDetails.getCreated_at());
        bankResponse.setAmount(bankDetailsModel.getAmount());
        bankResponse.setIs_active(bankDetailsModel.getIs_active());
        bankResponse.setUpdated_at(bankDetailsModel1.getUpdated_at());
        bankResponse.setId(existingBankDetails.getId());

        return bankResponse;
    }

    public ApiMessageResponse deleteBankDetails(int id) {
        BankDetailsModel existingBankDetails = bankDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bank details with id " + id + " not found"));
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

