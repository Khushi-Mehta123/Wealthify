package com.example.wealthify.repository;

import com.example.wealthify.models.ExpenseTypeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpenseTypeRepo extends JpaRepository<ExpenseTypeModel, Integer> {
}
