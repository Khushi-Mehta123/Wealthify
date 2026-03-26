package com.example.wealthify.repository;

import com.example.wealthify.models.MonthlySnapshotModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface MonthlySnapshotRepo extends JpaRepository<MonthlySnapshotModel, Integer> {

    @Query("SELECT m FROM MonthlySnapshotModel m WHERE m.user.id = :userId AND m.snapshot_month_year BETWEEN :start AND :end")
    Optional<MonthlySnapshotModel> findByUserAndMonth(Integer userId, Date start, Date end);

}
