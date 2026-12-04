package com.domain.employees.model;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "second_name", length = 100)
    private String secondName;

    @Column(name = "first_surname", nullable = false, length = 100)
    private String firstSurname;

    @Column(name = "second_surname", length = 100)
    private String secondSurname;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false, length = 20)
    private Gender gender;

    // Exclude to keep personal data out of logs.
    @ToString.Exclude
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "role", nullable = false, length = 100)
    private String role;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(name = "created_on", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant createdOn;

    public Employee(String firstName, String firstSurname, Gender gender,
                    LocalDate birthDate, String role) {
        this.firstName = firstName;
        this.firstSurname = firstSurname;
        this.gender = gender;
        this.birthDate = birthDate;
        this.role = role;
    }

    // Record duplication check.
    // New records have no ID so they are only equals to themselves.
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Employee employee)) {
            return false;
        }
        return id != null && id.equals(employee.getId());
    }

    @Override
    public int hashCode() {
        return Employee.class.hashCode();
    }
}