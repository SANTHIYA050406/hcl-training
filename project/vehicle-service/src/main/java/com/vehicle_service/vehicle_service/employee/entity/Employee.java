
package com.vehicle_service.vehicle_service.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @NotBlank(message = "Employee name is required")
    @Column(name = "employee_name", nullable = false, length = 100)
    private String employeeName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Column(name = "email", unique = true, length = 100)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{10,15}$",
            message = "Phone number must contain 10 to 15 digits"
    )
    @Column(name = "phone", nullable = false, length = 15)
    private String phone;

    @NotBlank(message = "Employee role is required")
    @Column(name = "role", nullable = false, length = 30)
    private String role;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
