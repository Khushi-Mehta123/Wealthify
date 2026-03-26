package com.example.wealthify.repository;

import com.example.wealthify.models.AssetCategories;
import com.example.wealthify.models.FamilyMemberModel;
import com.example.wealthify.models.InvestmentTypeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestmentTypeRepo extends JpaRepository<InvestmentTypeModel, Integer> {

}
