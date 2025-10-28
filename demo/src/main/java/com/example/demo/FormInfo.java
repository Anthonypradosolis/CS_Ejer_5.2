package com.example.demo;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FormInfo {
    @NotNull(message = "No puede estar vacia")
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private LocalDate date1;
    @NotNull(message = "No puede estar vacia")
    @DateTimeFormat(pattern = "dd-MM-yyyy")
    private LocalDate date2;

}