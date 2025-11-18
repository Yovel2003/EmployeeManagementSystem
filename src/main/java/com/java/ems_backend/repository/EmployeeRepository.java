package com.java.ems_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.ems_backend.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
