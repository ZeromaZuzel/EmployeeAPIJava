package com.domain.employees.mapper;

import com.domain.employees.dto.EmployeeRequest;
import com.domain.employees.dto.EmployeeResponse;
import com.domain.employees.model.Employee;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request) {
        Employee employee = new Employee(
                request.firstName(),
                request.firstSurname(),
                request.gender(),
                request.birthDate(),
                request.role()
        );

        employee.setSecondName(request.secondName());
        employee.setSecondSurname(request.secondSurname());

        if (request.active() != null) {
            employee.setActive(request.active());
        }

        return employee;
    }

    public void updateEntity(Employee employee, EmployeeRequest request) {
        employee.setFirstName(request.firstName());
        employee.setSecondName(request.secondName());
        employee.setFirstSurname(request.firstSurname());
        employee.setSecondSurname(request.secondSurname());
        employee.setGender(request.gender());
        employee.setBirthDate(request.birthDate());
        employee.setRole(request.role());
        if (request.active() != null) {
            employee.setActive(request.active());
        }
    }

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFirstName(),
                employee.getSecondName(),
                employee.getFirstSurname(),
                employee.getSecondSurname(),
                employee.getGender(),
                employee.getBirthDate(),
                calculateAge(employee.getBirthDate()),
                employee.getRole(),
                employee.isActive(),
                employee.getCreatedOn());
        );
    }

    // Age in the table didn't make sense as it gets outdated after a year.
    // Calculation is returned based on birthdate, it's never stored.
    private int calculateAge(LocalDate birthdate) {
        return Period.between(birthdate, LocalDate.now()).getYears();
    }
}

