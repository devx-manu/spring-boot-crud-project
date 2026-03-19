package com.pro.springbootcrudpro.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.springbootcrudpro.dto.Employee;
import com.pro.springbootcrudpro.repository.EmployeeRepository;

@Repository
public class EmployeeDao {

	@Autowired
	EmployeeRepository employeeRepository;
	
	public void insert(Employee employee) {
		
		employeeRepository.save(employee);
	}

	public void insertAll(List<Employee> employee) {
		employeeRepository.saveAll(employee);
		
	}

	
	public Optional<Employee> fetchById(long id) {
		return employeeRepository.findById(id);
		
	}
	
	public List<Employee> fetchByName(String name) {
		return employeeRepository.findAllByName(name);
	}
	
	public List<Employee> fetchByEmail(String email) {
		return employeeRepository.findAllByEmail(email);
	}
	
	public List<Employee> fetchByDepartment(String department) {
		return employeeRepository.findAllByDepartment(department);
	}
	
	public List<Employee> fetchBySalary(String salary) {
		return employeeRepository.findAllBySalary(salary);
	}

	public List<Employee> fetchAll() {
		return employeeRepository.findAll();
		
	}

	
	public String deleteById(long id) {
		Optional<Employee> e=employeeRepository.findById(id);
		if(e.isPresent()) {
			employeeRepository.deleteById(id);
			return "data deleted on thi id";
		}
		else {
			return "No data found on this id to delete";
		}
		
		
	}

	public String deleteAll() {
		List<Employee> list=employeeRepository.findAll();
		if(list.isEmpty()) {
			return "No data found to delete";
		}else {
			return "All data deleted";
		}
		
	}

	public  String updateById(Employee employee, long id) {
		Optional<Employee> e=employeeRepository.findById(id);
		if(e.isPresent()){
			Employee emp=e.get();
			long tempId=emp.getId();
			employee.setId(tempId);
			employeeRepository.save(employee);
			return "data updated by id";
		}
		else {
			employeeRepository.save(employee);
			return "No data found with this id to update, so created new user";
		}
	}
}
