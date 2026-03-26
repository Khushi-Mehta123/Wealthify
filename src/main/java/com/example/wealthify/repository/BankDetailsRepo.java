package com.example.wealthify.repository;

import com.example.wealthify.models.BankDetailsModel;
import com.example.wealthify.models.FamilyMemberModel;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface BankDetailsRepo extends JpaRepository<BankDetailsModel, Integer> {

    @Query("SELECT SUM(b.amount) FROM BankDetailsModel b WHERE b.user.id = :userId" +
       " AND b.created_at >= :startDate AND b.created_at <= :endDate")
    Double getTotalBankBalance(Integer userId, Date startDate, Date endDate);
}

