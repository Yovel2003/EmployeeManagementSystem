package com.java.ems_backend.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.java.ems_backend.dto.EmployeeDto;
import com.java.ems_backend.entity.Employee;
import com.java.ems_backend.exception.ResourceNotFoundException;
import com.java.ems_backend.mapper.EmployeeMapper;
import com.java.ems_backend.repository.EmployeeRepository;
import com.java.ems_backend.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee = EmployeeMapper.maptoEmployee(employeeDto);
		Employee savedemployee = employeeRepository.save(employee);
		return EmployeeMapper.maptoEmployeeDto(savedemployee);
	}

	@Override
	public EmployeeDto getEmployeeById(long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee was not exsit with given id" + id));

		return EmployeeMapper.maptoEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployee() {
		List<Employee> employees = employeeRepository.findAll();
		return employees.stream().map((employee) -> EmployeeMapper.maptoEmployeeDto(employee))
				.collect(Collectors.toList());
	}

	@Override
	public EmployeeDto updateEmployee(long employeeId, EmployeeDto updateemployee) {
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new ResourceNotFoundException("Employee is not exist with  given Id " + employeeId));

		employee.setFirstname(updateemployee.getFirstname());
		employee.setLastname(updateemployee.getLastname());
		employee.setEmail(updateemployee.getEmail());

		Employee update = employeeRepository.save(employee);
		return EmployeeMapper.maptoEmployeeDto(update);
	}

	@Override
	public void deleteEmployee(long employeeId) {
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new ResourceNotFoundException("Employee is not Exist with given Id :" + employeeId));
		employeeRepository.deleteById(employeeId);

	}

}
