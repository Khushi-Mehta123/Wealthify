package com.example.wealthify.Responses;

import lombok.Data;
import org.springframework.stereotype.Controller;

@Data
@Controller
public class ResponseMessage {

    private String CREATED = "Data created successfully";
    private String UPDATED = "Data updated successfully";
    private String DELETED = "Data deleted successfully";
    private String FETCHED = "Data get successfully";
    private String NOTFOUND = "Data not found";
}
