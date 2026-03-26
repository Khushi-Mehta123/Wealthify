package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.BankDetailsModel;
import com.example.wealthify.models.LoanDetailsModel;
import com.example.wealthify.repository.BankDetailsRepo;
import com.example.wealthify.repository.LoanDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanDetailsService {

    @Autowired
    private LoanDetailsRepo loanDetailsRepo;

    @Autowired
    private BankDetailsRepo bankDetailsRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public LoanDetailsModel addLoanDetails(LoanDetailsModel loanDetailsModel) {
        BankDetailsModel bank = getBank(loanDetailsModel.getBankData().getId());
        loanDetailsModel.setBankData(bank);
        return loanDetailsRepo.save(loanDetailsModel);
    }

    public LoanDetailsModel getLoanDetails(int id) {
        return loanDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan details with id " + id + " not found"));
    }

    public List<LoanDetailsModel> getAllLoanDetails() {
        return loanDetailsRepo.findAll();
    }

    public LoanDetailsModel updateLoanDetails(int id, LoanDetailsModel loanDetailsModel) {
        LoanDetailsModel existing = getLoanDetails(id);

        BankDetailsModel bank = getBank(loanDetailsModel.getBankData().getId());

        existing.setBankData(bank);
        existing.setPrincipal_amount(loanDetailsModel.getPrincipal_amount());
        existing.setCurrent_amount(loanDetailsModel.getCurrent_amount());
        existing.setInterest_amount(loanDetailsModel.getInterest_amount());
        return loanDetailsRepo.save(existing);
    }

    public ApiMessageResponse deleteLoanDetails(int id) {
        LoanDetailsModel existing = getLoanDetails(id);
        loanDetailsRepo.delete(existing);
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }

    private BankDetailsModel getBank(int id) {
        return bankDetailsRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bank details with id " + id + " not found"));
    }
}
