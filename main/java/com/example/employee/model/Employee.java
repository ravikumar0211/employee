package com.example.employee.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message ="Employee name is not blank")
    @Column(nullable = false)
    private String name;

    @Email(message ="Enter correct Email ID")
    @NotBlank(message ="Email is not blank")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message ="Department name is must")
    @Column(nullable = false)
    private String department;

    @Positive(message ="Salary isnot less than zero")
    private double salary;
}
