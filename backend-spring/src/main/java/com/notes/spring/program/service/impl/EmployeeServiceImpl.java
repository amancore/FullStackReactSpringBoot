package com.notes.spring.program.service.impl;

import com.notes.spring.program.dto.EmployeeDto;
import com.notes.spring.program.entity.Employee;
import com.notes.spring.program.exception.ResourceNotFound;
import com.notes.spring.program.mapper.EmployeeMapper;
import com.notes.spring.program.respository.EmployeeRepository;
import com.notes.spring.program.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        // dto->empl
        Employee employee = EmployeeMapper.ConvertEmployee(employeeDto);
        return EmployeeMapper.ConvertEmployeeDto(employeeRepository.save(employee));
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFound("Employee don't exists with given id" + employeeId));

        return EmployeeMapper.ConvertEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();  // coming from repo must be employee -> dto
        return employees.stream().map(EmployeeMapper::ConvertEmployeeDto).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto updatedEmployee) {
        Employee employee =employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFound("Employee don't exits by this id "+ employeeId));
        // update field
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        Employee saved = employeeRepository.save(employee);
        return EmployeeMapper.ConvertEmployeeDto(saved);
    }

    @Override
    public void deleteEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(()-> new ResourceNotFound("Employee don't exits by this id " + employeeId));
        employeeRepository.deleteById(employeeId);
    }
}

//STREAM
//Converts a list into a flow of items.
//Helps you apply functions like map(), filter(), sort() cleanly.
//Example: List → stream → process each item → result


// This can also be written
//(e) -> EmployeeMapper.ConvertEmployeeDto(e)



//Controller → calls Service
//Service → uses Repository
//Repository → talks to Database
// i have implements all the rules that is in the EmployeeService
//Controller → calls EmployeeService
//Actual logic → inside EmployeeServiceImpl