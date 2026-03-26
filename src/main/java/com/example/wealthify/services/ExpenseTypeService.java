package com.example.wealthify.services;

import com.example.wealthify.GlobalException.ResourceNotFoundException;
import com.example.wealthify.Responses.ApiMessageResponse;
import com.example.wealthify.Responses.ResponseMessage;
import com.example.wealthify.models.ExpenseTypeModel;
import com.example.wealthify.repository.ExpenseRepo;
import com.example.wealthify.repository.ExpenseTypeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ExpenseTypeService {

    @Autowired
    private ExpenseTypeRepo expenseTypeRepo;

    @Autowired
    private ExpenseRepo expenseRepo;

    @Autowired
    private ResponseMessage responseMessage;

    public ExpenseTypeModel createExpenseType(ExpenseTypeModel expenseTypeModel) {
        return expenseTypeRepo.save(expenseTypeModel);
    }

    public ExpenseTypeModel updateExpenseType(int id,ExpenseTypeModel expenseTypeModel) {
        ExpenseTypeModel oldExpenseData = getExpenseType(id);

        oldExpenseData.setExpense_type_name(expenseTypeModel.getExpense_type_name());
        return expenseTypeRepo.save(oldExpenseData);
    }

    public ExpenseTypeModel getExpenseType(int id) {
        return expenseTypeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense type with id " + id + " not found"));
    }

    public List<ExpenseTypeModel> getAllExpenseTypes() {
        return expenseTypeRepo.findAll();
    }

    public ApiMessageResponse deleteExpenseType(int id) {
        ExpenseTypeModel expenseTypeModel = getExpenseType(id);

        if (expenseRepo.existsByExpenseTypeId(expenseTypeModel)) {
            return new ApiMessageResponse(
                    false,
                    Collections.singletonList("Cannot delete expense type id " + id + " because it is used in expense records"),
                    "Delete blocked"
            );
        }

//        expenseTypeRepo.delete(expenseTypeModel);
        expenseTypeModel.setIs_active(false);
        return new ApiMessageResponse(true, responseMessage.getDELETED());
    }
}
