package com.pro.springbootcrudpro.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.springbootcrudpro.dao.EmployeeDao;
import com.pro.springbootcrudpro.dto.Employee;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao employeeDao;

	public String insert(Employee employee) {
		employeeDao.insert(employee);
		return "data saved";
		
	}

	public String insertAll(List<Employee> employee) {
		employeeDao.insertAll(employee);
		return "All data saved";
	}

	public Object fetchById(long id) {
		Optional<Employee> e=employeeDao.fetchById(id);
		if(e.isPresent()) {
			return e.get();
		}
		else {
			return "No data found on this id";
		}
		
	}
	
	public Object fetchByName(String name) {
		List<Employee> list=employeeDao.fetchByName(name);
		if(list.isEmpty()) {
			return "No data found on this name";
		}
		else {
			return list;
		}
		
	}
	
	public Object fetchByEmail(String email) {
		List<Employee> list=employeeDao.fetchByEmail(email);
		if(list.isEmpty()) {
			return "No data found on this email";
		}
		else {
			return list;
		}
	}
	
	public Object fetchByDepartment(String department) {
		List<Employee> list=employeeDao.fetchByDepartment(department);
		if(list.isEmpty()) {
			return "No data found on this department";
		}
		else {
			return list;
		}
	}
	
	public Object fetchBySalary(String salary) {
		List<Employee> list=employeeDao.fetchBySalary(salary);
		if(list.isEmpty()) {
			return "No data found on this salary";
		}
		else {
			return list;
		}
	}

	public Object fetchAll() {
		List<Employee> list=employeeDao.fetchAll();
		if(list.isEmpty()) {
			return "No data found";
		}else {
			return list;
		}
		
	}

	public String deleteById(long id) {
		return employeeDao.deleteById(id);
		
	}

	public String deleteAll() {
		return employeeDao.deleteAll();
	}

	public String updateById(Employee employee, long id) {
		return employeeDao.updateById(employee, id);
	}
}
