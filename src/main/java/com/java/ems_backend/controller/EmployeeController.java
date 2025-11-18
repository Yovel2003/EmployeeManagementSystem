package com.java.ems_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.java.ems_backend.dto.EmployeeDto;
import com.java.ems_backend.service.EmployeeService;
import com.java.ems_backend.service.impl.EmployeeServiceImpl;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@RestController
@RequestMapping("/ems-backend")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/signup")
	public ResponseEntity<EmployeeDto> createEmployye(@RequestBody EmployeeDto employeeDto){
		EmployeeDto savedEmployeed = employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(savedEmployeed,HttpStatus.CREATED);
		
	}
	@GetMapping("{id}")
	//localhost:8080/ems-backend/1
	public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id")long id){
		EmployeeDto savedEmployeed = employeeService.getEmployeeById(id);
		return new ResponseEntity<>(savedEmployeed,HttpStatus.FOUND);
		
	}
	@GetMapping("/getAllEmp")
	public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
		List<EmployeeDto> savedEmployeed = employeeService.getAllEmployee();
		return new ResponseEntity<>(savedEmployeed,HttpStatus.FOUND);
		
	}
	@PutMapping("{id}")
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") long employeeId,@RequestBody EmployeeDto updateemployee){
		EmployeeDto update = employeeService.updateEmployee(employeeId, updateemployee);
		return new ResponseEntity<>(update,HttpStatus.OK);
	}
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") long employeeId) {
		employeeService.deleteEmployee(employeeId);
		return ResponseEntity.ok("Your Data successfully deleted!!");
	}

}
