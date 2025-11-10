package com.example.lab5validate.moudle;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tracker {

    @NotEmpty
    @Size(min = 3,message = "ID must be above 2")
    private String id;
    @NotEmpty
    @Size(min = 9,message = "Title must be above 8")
    private String title;
    @NotEmpty
    @Size(min = 16,message = "Descripton must be above 15")
    private String description;
    @NotEmpty
    @Pattern(regexp = "^(Not Started|In Progress|Completed)$",
            message = "Status must be Not Started, In Progress, or Completed only")
    private String status;
    @NotEmpty
    @Size(min = 7 , message = "company name length must be above 6")
    private String companyname;


}
