package com.example.wealthify.repository;

import com.example.wealthify.models.FamilyMemberModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FamilyMemberRepo extends JpaRepository<FamilyMemberModel, Integer> {
}
