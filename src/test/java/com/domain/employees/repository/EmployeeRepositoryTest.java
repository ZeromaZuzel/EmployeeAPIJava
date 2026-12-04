package com.domain.employees.repository;

import com.domain.employees.model.Employee;
import com.domain.employees.model.Gender;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

//
//    ('Cristina', 'Rivera', 'Garza', NULL, 'FEMALE', '1990-12-04', 'Backend Developer', TRUE),
//            ('Mariano', NULL, 'Azuela', 'Gonzalez', 'MALE', '1985-02-14', 'Frontend Developer', TRUE),
//            ('Xavier', NULL, 'Velasco', NULL, 'MALE', '1971-05-10', 'Project Architect', TRUE),
//            ('Ramón', 'Modesto', 'Lopez-Velarde', 'Berumen', 'MALE', '1995-07-21', 'Backend Developer', TRUE),
//            ('Juan', 'Nepomuceno', 'Pérez', 'Rulfo', 'MALE', '1991-09-19', 'Project Manager', FALSE),
//            ('Rosario', 'Alicia', 'Castellanos', 'Figueroa', 'FEMALE', '2001-11-24', 'QA Engineer', TRUE)


    @BeforeEach
    void SetUp() {
        employeeRepository.save(createEmployee("Cristina", "Rivera", "Garza", null));
        employeeRepository.save(createEmployee("Xavier", null, "Velasco", null));
        employeeRepository.save(createEmployee("Ramón", "Modesto", "López-Velarde", "Berumen"));
        employeeRepository.save(createEmployee("Rosario", "Alicia", "Castellanos", "Figueroa"));
        employeeRepository.save(createEmployee("Antonio", null, "Velasco", "Piña"));
    }

    @Test
    void saveSetsIdCreatedOnAndActive() {
        Employee saved = employeeRepository.saveAndFlush(createEmployee("Alex", null, "Rivera", null));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedOn()).isNotNull();
        assertThat(saved.isActive()).isTrue();
    }

    @Test
    void searchByNameIgnoresCase() {
        List<Employee> result = employeeRepository.searchByName("CRISTINA");

        assertThat(result).extracting(Employee::getFirstName).containsExactly("Cristina");
    }

    @Test
    void searchByNameMatchesPartOfAnyNameField() {
        List<Employee> result = employeeRepository.searchByName("vela");

        assertThat(result).extracting(Employee::getFirstName).containsExactly("Xavier", "Ramón", "Antonio");
    }

    @Test
    void searchByNameMatchesSecondName() {
        List<Employee> result = employeeRepository.searchByName("ali");

        assertThat(result).extracting(Employee::getFirstName).containsExactly("Rosario");
    }

    @Test
    void searchByNameReturnsEmptyListWhenNothingMatches() {
        List<Employee> result = employeeRepository.searchByName("zzz");

        assertThat(result).isEmpty();
    }

    private Employee createEmployee(String firstName, String secondName,
                                    String firstSurname, String secondSurname) {
        Employee employee = new Employee(firstName, firstSurname, Gender.UNDISCLOSED,
                LocalDate.of(1990, 1, 15), "Developer");
        employee.setSecondName(secondName);
        employee.setSecondSurname(secondSurname);
        return employee;
    }

}
