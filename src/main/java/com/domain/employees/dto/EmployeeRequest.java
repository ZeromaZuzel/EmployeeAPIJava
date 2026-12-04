package com.domain.employees.dto;

import com.domain.employees.model.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.OptBoolean;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.time.LocalDate;

// POST/PUT body with database column sizes for exception control.
public record EmployeeRequest (
    @NotBlank @Size(max = 100)
    String firstName,

    @Size(max = 100)
    String secondName,

    @NotBlank @Size(max = 100)
    String firstSurname,

    @Size(max = 100)
    String secondSurname,

    @NotNull
    Gender gender,

    @NotNull @Past @JsonFormat(pattern = "dd-MM-uuuu", lenient = OptBoolean.FALSE)
    @Schema(type = "string", example = "04-12-1990")
    LocalDate birthDate,

    @NotBlank @Size(max = 100)
    String role,

    Boolean active
){}
