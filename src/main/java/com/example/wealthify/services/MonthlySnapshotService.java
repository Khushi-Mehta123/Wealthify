package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.models.MonthlySnapshotModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Service
public class MonthlySnapshotService {

    @Autowired
    private ExpenseRepo expenseRepository;

    @Autowired
    private InvestmentRepo investmentRepository;

    @Autowired
    private LoanDetailsRepo loanDetailsRepository;

    @Autowired
    private BankDetailsRepo bankDetailsRepository;

    @Autowired
    private MonthlySnapshotRepo monthlySnapshotRepository;
    @Autowired
    private UserRepo userRepo;


    public MonthlySnapshotModel getMonthlySnapshot(Integer userId) {
        LocalDate now = LocalDate.now();

        Date startDate = java.sql.Date.valueOf(now.withDayOfMonth(1));
        Date endDate = java.sql.Date.valueOf(now.withDayOfMonth(now.lengthOfMonth()));


        Double expense = expenseRepository.getTotalExpense(userId, startDate, endDate);
        Double invested = investmentRepository.getTotalInvested(userId, startDate, endDate);
        Double loan = loanDetailsRepository.getTotalLoan(userId, startDate, endDate);
        Double bank = bankDetailsRepository.getTotalBankBalance(userId, startDate, endDate);

        MonthlySnapshotModel snapshot = new MonthlySnapshotModel();

        snapshot.setExpense_amount(expense != null ? expense : 0.0);
        snapshot.setInvestment_invested_amount(invested != null ? invested : 0.0);
        snapshot.setLoan_amount(loan != null ? loan : 0.0);
        snapshot.setBank_amount(bank != null ? bank : 0.0);
        snapshot.setSnapshot_month_year(new Date());
        return snapshot;
    }

    public ApiMessageResponse UpdateData(Integer userId, String type, Double existingAmount, Date createdAt, Double updatedAmount) {

        LocalDate date = createdAt.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        Date startDate = java.sql.Date.valueOf(date.withDayOfMonth(1));
        Date endDate = java.sql.Date.valueOf(date.withDayOfMonth(date.lengthOfMonth()));

        MonthlySnapshotModel snapshot = monthlySnapshotRepository
                .findByUserAndMonth(userId, startDate, endDate)
                .orElseThrow(() -> new ResourceNotFoundException("Snapshot not found"));

        // 🔥 Update based on type
        switch (type) {

            case "Expense":
                snapshot.setExpense_amount(
                        snapshot.getExpense_amount() - existingAmount + updatedAmount
                );
                break;

            case "Investment":
                snapshot.setInvestment_invested_amount(
                        snapshot.getInvestment_invested_amount() - existingAmount + updatedAmount
                );
                break;

            case "Bank":
                snapshot.setBank_amount(
                        snapshot.getBank_amount() - existingAmount + updatedAmount
                );
                break;

            case "Loan":
                snapshot.setLoan_amount(
                        snapshot.getLoan_amount() - existingAmount + updatedAmount
                );
                break;
        }

        monthlySnapshotRepository.save(snapshot);

        return new ApiMessageResponse(true, "Snapshot updated successfully");
    }

    public ApiMessageResponse updateMonthlySnapshot(Integer userId, String type, Double amount, Date createdAt) {

        LocalDate date = createdAt.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        Date startDate = java.sql.Date.valueOf(date.withDayOfMonth(1));
        Date endDate = java.sql.Date.valueOf(date.withDayOfMonth(date.lengthOfMonth()));

        MonthlySnapshotModel snapshot = monthlySnapshotRepository
                .findByUserAndMonth(userId, startDate, endDate)
                .orElseThrow(() -> new ResourceNotFoundException("Snapshot not found"));

        // 🔥 Update based on type
        switch (type) {

            case "Expense":
                snapshot.setExpense_amount(
                        snapshot.getExpense_amount() + amount
                );
                break;

            case "Investment":
                snapshot.setInvestment_invested_amount(
                        snapshot.getInvestment_invested_amount() + amount
                );
                break;

            case "Bank":
                snapshot.setBank_amount(
                        snapshot.getBank_amount() + amount
                );
                break;

            case "Loan":
                snapshot.setLoan_amount(
                        snapshot.getLoan_amount() + amount
                );
                break;
        }

        monthlySnapshotRepository.save(snapshot);

        return new ApiMessageResponse(true, "Snapshot updated successfully");
    }

    public ApiMessageResponse deleteMonthlySnapshot(Integer userId, String type, Double amount, Date createdAt) {

        LocalDate date = createdAt.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        Date startDate = java.sql.Date.valueOf(date.withDayOfMonth(1));
        Date endDate = java.sql.Date.valueOf(date.withDayOfMonth(date.lengthOfMonth()));
        MonthlySnapshotModel snapshot = monthlySnapshotRepository
                .findByUserAndMonth(userId, startDate, endDate)
                .orElseThrow(() -> new ResourceNotFoundException("Snapshot not found"));

        switch (type) {

            case "Expense":
                snapshot.setExpense_amount(
                        snapshot.getExpense_amount() - amount
                );
                break;

            case "Investment":
                snapshot.setInvestment_invested_amount(
                        snapshot.getInvestment_invested_amount() - amount
                );
                break;

            case "Bank":
                snapshot.setBank_amount(
                        snapshot.getBank_amount() - amount
                );
                break;

            case "Loan":
                snapshot.setLoan_amount(
                        snapshot.getLoan_amount() - amount
                );
                break;
        }
        monthlySnapshotRepository.save(snapshot);
        return new ApiMessageResponse(true, "Snapshot data of "+ type + " successfully" );

    }
}
