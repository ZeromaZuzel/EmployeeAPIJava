package com.domain.employees.repository;

import com.domain.employees.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Using regular JPA Query - No hardening, escaping, or validations added.
    @Query(
            "SELECT e FROM Employee e" +
            " WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%'))" +
            " OR LOWER(e.secondName) LIKE LOWER(CONCAT('%', :name, '%'))" +
            " OR LOWER(e.firstSurname) LIKE LOWER(CONCAT('%', :name, '%'))" +
            " OR LOWER(e.secondSurname) LIKE LOWER(CONCAT('%', :name, '%'))" +
            " ORDER BY e.id"
    )
    List<Employee> searchByName(@Param("name") String name);
}
