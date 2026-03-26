package com.example.wealthify.repository;

import com.example.wealthify.models.InvestmentModel;
import com.example.wealthify.models.InvestmentTypeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public interface InvestmentRepo extends JpaRepository<InvestmentModel, Integer> {

	@Query("SELECT SUM(i.invested_amount) FROM InvestmentModel i WHERE i.user.id = :userId " +
			"AND i.created_at >= :startDate AND i.created_at <= :endDate")
	Double getTotalInvested(Integer user_id, Date startDate, Date endDate);
}
