package com.notes.spring.program.controller;


import com.notes.spring.program.dto.EmployeeDto;
import com.notes.spring.program.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    // build add rest api
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmp = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmp, HttpStatus.CREATED);
    }

    // build get rest api
    @GetMapping("/{id}")  // url template variable
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable("id") Long id){
        EmployeeDto employeeDto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employeeDto);
    }


    // build getAll employee rest api
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
        List<EmployeeDto> employeeDtos= employeeService.getAllEmployee();
        return ResponseEntity.ok(employeeDtos);
    }

    // build updated employee rest api
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updatedEmployee (@PathVariable("id") Long id,@RequestBody EmployeeDto updatedEmployeeDto){
        EmployeeDto employeeDto = employeeService.updateEmployeeById(id, updatedEmployeeDto);
        return ResponseEntity.ok(employeeDto);
    }

    // build delete employee rest api
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable("id") Long id){
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.ok("Employee deleted by id " + id);
    }
}
//requestbody
// take the json body -> dto auto
