package com.example.lab5validate2.moudle;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;



    @Data
    @AllArgsConstructor

    public class Event {
        @NotEmpty
        @Size(min = 3 , message = "ID length must be above 2")
        private String id;
        @NotEmpty
        @Size(min = 16 , message = "decscripton length must be above 15")
        private String description;
        @NotNull
        @PositiveOrZero
        @Min(value = 26,message = "capacity")
        private int capacity;
        @JsonFormat(pattern="yyyy-MM-dd")
        private LocalDate startdate;
        @JsonFormat(pattern="yyyy-MM-dd")
        private LocalDate enddate;

    }


