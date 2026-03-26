package com.example.wealthify.controller;

import com.example.wealthify.models.MonthlySnapshotModel;
import com.example.wealthify.services.MonthlySnapshotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class MonthlySnapshotController {

    @Autowired
    private MonthlySnapshotService monthlySnapshotService;

    public MonthlySnapshotModel getMonthlySnapshotModel(Authentication authentication) {
        Integer userId = null;
        if (authentication != null && authentication.getDetails() instanceof Map<?, ?> details) {
            Object idObj = details.get("id");
            if (idObj instanceof Number number) {
                userId = number.intValue();
            } else if (idObj != null) {
                userId = Integer.parseInt(idObj.toString());
            }


        }
        return monthlySnapshotService.getMonthlySnapshot( userId);
    }

}
