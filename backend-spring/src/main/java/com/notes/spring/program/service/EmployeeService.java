package com.notes.spring.program.service;

import com.notes.spring.program.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto> getAllEmployee();
    EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto updatedEmployee);
    void deleteEmployeeById(Long employeeId);
}

//Contains the business logic for employees.
//Acts as a bridge between controller and repository.
// controller will call this service


// service will :
//Find employee with ID = 2
//Replace {old_data} -> {new_data}
//Save updated record
//Return updated DTO