package com.example.wealthify.repository;

import com.example.wealthify.models.ExpenseModel;
import com.example.wealthify.models.ExpenseTypeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface ExpenseRepo extends JpaRepository<ExpenseModel, Integer> {
	boolean existsByExpenseTypeId(ExpenseTypeModel expenseTypeModel);

	@Query("SELECT SUM(e.amount) FROM ExpenseModel e WHERE e.user.id" +
			" = :userId AND e.expense_date >= :startDate AND e.expense_date <= :endDate")
	Double getTotalExpense(Integer userId, Date startDate,Date endDate);

}
