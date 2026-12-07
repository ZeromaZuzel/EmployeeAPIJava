package com.domain.employees.controller;

import com.domain.employees.config.SecurityConfig;
import com.domain.employees.dto.EmployeeResponse;
import com.domain.employees.exception.EmployeeNotFoundException;
import com.domain.employees.model.Gender;
import com.domain.employees.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.time.LocalDate;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
@Import(SecurityConfig.class)
@WithMockUser
public class EmployeeControllerTest {

    private static final String VALID_BODY = """
            {
                "firstName": "Xavier",
                "firstSurname": "Velasco",
                "gender": "MALE",
                "birthDate": "04-12-1990",
                "role": "Developer",
            }
            """;

    private static final EmployeeResponse EMPLOYEE_RESPONSE = new EmployeeResponse(
            1L,
            "Xavier",
            null,
            "Velasco",
            null,
            Gender.MALE, LocalDate.of(1990, 12, 4),
            37,
            "Developer",
            true,
            Instant.parse("2026-12-01T10:30:00Z")
    );

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void findByIdReturnsEmployee() throws Exception {
        when(employeeService.findById(1L)).thenReturn(EMPLOYEE_RESPONSE);

        mockMvc.perform(get("/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Xavier"))
                .andExpect(jsonPath("$.birthDate").value("04-12-1990"))
                .andExpect(jsonPath("$.age").value(37));
    }

    @Test
    void findByIdReturns404WhenEmployeeDoesNotExist() throws Exception {
        when(employeeService.findById(99L)).thenThrow(new EmployeeNotFoundException(99L));

        mockMvc.perform(get("/employees/99"))
                .andExpect(status().isNotFound());
    }



}
