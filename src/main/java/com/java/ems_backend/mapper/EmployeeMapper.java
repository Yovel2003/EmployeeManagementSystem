package com.java.ems_backend.mapper;

import com.java.ems_backend.dto.EmployeeDto;
import com.java.ems_backend.entity.Employee;

public class EmployeeMapper {

	public static EmployeeDto maptoEmployeeDto(Employee employee) {
		return new EmployeeDto(employee.getId(),
				employee.getFirstname(),
				employee.getLastname(), 
				employee.getEmail());

	}

	public static Employee maptoEmployee(EmployeeDto employeedto) {
		return new Employee(employeedto.getId(),
				employeedto.getFirstname(), 
				employeedto.getLastname(),
				employeedto.getEmail());
	}
}
