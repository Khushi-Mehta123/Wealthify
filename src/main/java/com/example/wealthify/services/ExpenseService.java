package com.example.wealthify.services;

import com.example.wealthify.RequestDTO.ExpenseRequestDTO;
import com.example.wealthify.ResponseDTO.ExpenseResponse;
import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.ExpenseModel;
import com.example.wealthify.models.ExpenseTypeModel;
import com.example.wealthify.models.UserModel;
import com.example.wealthify.repository.ExpenseRepo;
import com.example.wealthify.repository.ExpenseTypeRepo;
import com.example.wealthify.repository.UserRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepo expenseRepo;

    @Autowired
    private ExpenseTypeRepo expenseTypeRepo;

    @Autowired
    private ResponseMessage responseMessage;

    @Autowired
    private MonthlySnapshotService monthlySnapshotService;

    @Autowired
    private UserRepo userRepo;

    @Transactional
    public ExpenseResponse addExpenseData(ExpenseRequestDTO expenseModel, Integer userId) {
        UserModel user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // 2. Get expense type
        ExpenseTypeModel expenseType = expenseTypeRepo.findById(expenseModel.getExpense_type_id())
                .orElseThrow(() -> new ResourceNotFoundException("Expense type not found"));

        // 3. Create entity
        ExpenseModel expense = new ExpenseModel();
        expense.setUser(user);
        expense.setExpenseTypeId(expenseType);
        expense.setAmount(expenseModel.getAmount());
        expense.setExpense_date(expenseModel.getExpense_date());

        // 4. Save
        ExpenseModel savedExpense = expenseRepo.save(expense);

        // 5. Update snapshot
        monthlySnapshotService.updateMonthlySnapshot(
                userId,
                "Expense",
                savedExpense.getAmount(),
                savedExpense.getExpense_date()
        );

        ExpenseResponse expenseResponseDTO = new ExpenseResponse();
        expenseResponseDTO.setAmount(savedExpense.getAmount());
        expenseResponseDTO.setId(expense.getId());

        expenseResponseDTO.setExpense_type_name(
                expenseType.getExpense_type_name()
        );
        expenseResponseDTO.setExpense_type_id(expenseType.getId());
        expenseResponseDTO.setExpense_date(expenseModel.getExpense_date());
        expenseResponseDTO.setIs_debit(expenseModel.getIs_debit());
        expenseResponseDTO.setCreated_at(savedExpense.getCreated_at());
        expenseResponseDTO.setUpdated_at(savedExpense.getUpdated_at());
        expenseResponseDTO.setIs_active(savedExpense.getIs_active());

        return expenseResponseDTO;
    }

    public ExpenseResponse getExpenseData(int id) {

        ExpenseModel expenseData = expenseRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with id " + id + " not found"));

        ExpenseResponse expenseResponseDTO = new ExpenseResponse();
        expenseResponseDTO.setAmount(expenseData.getAmount());
        expenseResponseDTO.setId(expenseData.getId());
        expenseResponseDTO.setExpense_type_name(
                expenseData.getExpenseTypeId().getExpense_type_name()
        );
        expenseResponseDTO.setExpense_type_id(expenseData.getId());
        expenseResponseDTO.setExpense_date(expenseData.getExpense_date());
        expenseResponseDTO.setIs_debit(expenseData.getIs_debit());
        expenseResponseDTO.setCreated_at(expenseData.getCreated_at());
        expenseResponseDTO.setUpdated_at(expenseData.getUpdated_at());
        expenseResponseDTO.setIs_active(expenseData.getIs_active());

        return expenseResponseDTO;

    }

    // active expense
    public List<ExpenseResponse> getAllExpenseData() {
        List<ExpenseModel> expenseModels = expenseRepo.findAll().stream()
                .filter(ExpenseModel::getIs_active)
                .toList();;

        List<ExpenseResponse> responseList = new ArrayList<>();

        for (ExpenseModel expenseModel : expenseModels) {

            ExpenseResponse dto = new ExpenseResponse();

            dto.setId(expenseModel.getId());
            dto.setAmount(expenseModel.getAmount());

            dto.setExpense_type_name(
                    expenseModel.getExpenseTypeId().getExpense_type_name()
            );
            dto.setExpense_type_id(expenseModel.getExpenseTypeId().getId());
            dto.setExpense_type_id(expenseModel.getExpenseTypeId().getId());
            dto.setExpense_date(expenseModel.getExpense_date());
            dto.setIs_debit(expenseModel.getIs_debit());
            dto.setIs_active(expenseModel.getIs_active());
            dto.setCreated_at(expenseModel.getCreated_at());
            dto.setUpdated_at(expenseModel.getUpdated_at());


            responseList.add(dto);
        }

        return responseList;
    }

    public ExpenseResponse updateExpenseData(int id, ExpenseRequestDTO expenseModel) {
        ExpenseModel existingExpense = expenseRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with id " + id + " not found"));

        ExpenseTypeModel expenseTypeData = expenseTypeRepo.findById(expenseModel.getExpense_type_id())
                .orElseThrow(() -> new ResourceNotFoundException("Expense type with id " + expenseModel.getExpense_type_id() + " not found"));

        monthlySnapshotService.updateMonthlySnapshot(
                existingExpense.getUser().getId(),
                "Expense",
                existingExpense.getAmount(),
                existingExpense.getExpense_date(),
                expenseModel.getAmount()
        );

        existingExpense.setExpenseTypeId(expenseTypeData);
        existingExpense.setAmount(expenseModel.getAmount());
        existingExpense.setExpense_date(expenseModel.getExpense_date());
        existingExpense.setIs_debit(expenseModel.getIs_debit());

        expenseRepo.save(existingExpense);

        ExpenseResponse expenseResponseDTO = new ExpenseResponse();
        expenseResponseDTO.setAmount(existingExpense.getAmount());
        expenseResponseDTO.setId(existingExpense.getId());
        expenseResponseDTO.setExpense_type_name(
                existingExpense.getExpenseTypeId().getExpense_type_name()
        );
        expenseResponseDTO.setExpense_type_id(existingExpense.getId());
        expenseResponseDTO.setExpense_date(existingExpense.getExpense_date());
        expenseResponseDTO.setIs_debit(existingExpense.getIs_debit());
        expenseResponseDTO.setCreated_at(existingExpense.getCreated_at());
        expenseResponseDTO.setUpdated_at(existingExpense.getUpdated_at());
        expenseResponseDTO.setIs_active(existingExpense.getIs_active());



        return expenseResponseDTO;
    }

    public ApiMessageResponse deleteExpenseData(int id) {
        ExpenseModel existingExpense = expenseRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense with id " + id + " not found"));

//        expenseRepo.delete(existingExpense);
        existingExpense.setIs_active(false);
        expenseRepo.save(existingExpense);
        monthlySnapshotService.deleteMonthlySnapshot(
                existingExpense.getUser().getId(),
                "Expense",
                existingExpense.getAmount(),
                existingExpense.getExpense_date()
        );
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }

    private ExpenseTypeModel getExpenseType(ExpenseRequestDTO expenseModel) {
        if (expenseModel.getExpense_type_id() == null) {
            throw new ResourceNotFoundException("Expense type is required");
        }

        return expenseTypeRepo.findById(expenseModel.getExpense_type_id())
                .orElseThrow(() -> new ResourceNotFoundException("Expense type with id " + expenseModel.getExpense_type_id() + " not found"));
    }
}
