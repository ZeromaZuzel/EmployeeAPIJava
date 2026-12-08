package com.domain.employees.dto;

import com.domain.employees.model.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.time.LocalDate;

public record EmployeeResponse (
    Long id,
    String firstName,
    String secondName,
    String firstSurname,
    String secondSurname,
    Gender gender,
    @JsonFormat(pattern = "dd-MM-uuuu") @Schema(type = "string", example = "04-12-1990") LocalDate birthDate,
    int age,
    String role,
    boolean active,
    Instant createdOn
){}
