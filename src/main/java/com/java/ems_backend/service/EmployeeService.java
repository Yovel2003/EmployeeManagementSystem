package com.java.ems_backend.service;

import java.util.List;

import com.java.ems_backend.dto.EmployeeDto;

public interface EmployeeService {
 
	EmployeeDto createEmployee(EmployeeDto employeeDto);
	EmployeeDto getEmployeeById(long id);
	List<EmployeeDto> getAllEmployee();
	EmployeeDto updateEmployee(long employeeId,EmployeeDto updateemployee);
	void deleteEmployee(long EmployeeId);
}
