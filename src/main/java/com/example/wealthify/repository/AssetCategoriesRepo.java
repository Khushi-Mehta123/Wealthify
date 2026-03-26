package com.example.wealthify.repository;

import com.example.wealthify.models.AssetCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetCategoriesRepo extends JpaRepository<AssetCategories, Integer> {



}
