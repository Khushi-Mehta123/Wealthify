package com.example.wealthify.repository;

import com.example.wealthify.models.LoanDetailsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface LoanDetailsRepo extends JpaRepository<LoanDetailsModel, Integer> {

    @Query("SELECT SUM(i.principal_amount) from  LoanDetailsModel i where i.user.id = :userId " +
            "AND i.created_at >= :startDate AND i.created_at <= :endDate")
    Double getTotalLoan(Integer userId, Date startDate, Date endDate);
}
