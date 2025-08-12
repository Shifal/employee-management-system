package com.shifal.ems.service;

import com.shifal.ems.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto> getAllEmployees();
    EmployeeDto updateEmployee(Long EmployeeId, EmployeeDto updatedEmployee);
    void deleteEmployee(Long employeeId);
}
