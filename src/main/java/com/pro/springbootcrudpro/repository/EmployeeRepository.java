package com.pro.springbootcrudpro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.springbootcrudpro.dto.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	List<Employee> findAllByName(String name);
	List<Employee> findAllByEmail(String email);
	List<Employee> findAllByDepartment(String department);
	List<Employee> findAllBySalary(String salary);
}
