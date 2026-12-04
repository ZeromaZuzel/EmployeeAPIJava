package com.domain.employees.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class EmployeeTest {

    @Test
    void newEmployeeIsActive() { assertThat(createEmployee().isActive()).isTrue();}

    @Test
    void newEmployeeWithoutIdEqualsItself() {
        Employee employee = createEmployee();

        assertThat(employee).isEqualTo(employee);
    }

    @Test
    void newEmployeesWithSameDataAreNotEqual() {
        assertThat(createEmployee()).isNotEqualTo(createEmployee());
    }

    @Test
    void allEmployeesHaveSameHashCode() {
        assertThat(createEmployee().hashCode()).isEqualTo(createEmployee().hashCode());
    }

    private Employee createEmployee() {
        return new Employee("Xavier", "Velasco", Gender.MALE, LocalDate.of(1990, 12, 4), "Developer");
    }
}
