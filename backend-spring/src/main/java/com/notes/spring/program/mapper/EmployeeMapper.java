package com.notes.spring.program.mapper;

import com.notes.spring.program.dto.EmployeeDto;
import com.notes.spring.program.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto ConvertEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    public static Employee ConvertEmployee(EmployeeDto employeeDto){
        return new Employee(
            employeeDto.getId(),
            employeeDto.getFirstName(),
            employeeDto.getLastName(),
            employeeDto.getEmail()
        );
    }
}
