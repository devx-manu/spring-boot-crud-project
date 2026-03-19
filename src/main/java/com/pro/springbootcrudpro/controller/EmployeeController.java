package com.pro.springbootcrudpro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pro.springbootcrudpro.dto.Employee;
import com.pro.springbootcrudpro.service.EmployeeService;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping
	public String insert(@RequestBody Employee employee) {
		return employeeService.insert(employee);
	}
	
	@PostMapping("/all")
	public String insertAll(@RequestBody List<Employee> employee) {
		return employeeService.insertAll(employee);
	}

	@GetMapping("/id")
	public Object fetchById(@RequestParam long pk) {
		return employeeService.fetchById(pk);
	}
	
	@GetMapping("/ename")
	public Object fetchByName(@RequestParam String name) {
		return employeeService.fetchByName(name);
	}
	
	@GetMapping("/mail")
	public Object fetchByMail(@RequestParam String email) {
		return employeeService.fetchByEmail(email);
	}
	
	@GetMapping("/department")
	public Object fetchByDepartment(@RequestParam String department) {
		return employeeService.fetchByDepartment(department);
	}
	
	@GetMapping("/salary")
	public Object fetchBSalary(@RequestParam String salary) {
		return employeeService.fetchBySalary(salary);
	}
	
	@GetMapping
	public Object fetchAll() {
		return employeeService.fetchAll();
	}
	
	@DeleteMapping("/id")
	public String deleteById(@PathVariable long pk) {
		return employeeService.deleteById(pk);
	}
	
	@DeleteMapping
	public String deleteAll() {
		return employeeService.deleteAll();
	}
	
	@PutMapping("/update")
	public String updateById(@RequestBody Employee employee,@RequestParam long id) {
		return employeeService.updateById(employee,id);
	}
	
	
//	Work in progress
	
	
//	@PatchMapping("/update")
//	public String updateOneAttributeById(@RequestBody Employee employee,@RequestParam long i) {
//		return employeeService.updateById(employee,id);
//	}
}
