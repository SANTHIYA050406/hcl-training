
package com.vehicle_service.vehicle_service.employee.service;

import com.vehicle_service.vehicle_service.employee.entity.Employee;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Page<Employee> getAllEmployees(Pageable pageable);

    Optional<Employee> getEmployeeById(Long employeeId);

    Employee updateEmployee(Long employeeId, Employee employee);

    void deleteEmployee(Long employeeId);
}
