package com.apacheCamel.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.apacheCamel.bean.Employee;

@Service
public class EmployeeService {
	private final List<Employee> employees = new ArrayList<>();

	public EmployeeService() {
		// Adding some hardcoded employees
		employees.add(new Employee(1, "John Doe", "Engineering"));
		employees.add(new Employee(2, "Jane Smith", "Marketing"));
	}

	public List<Employee> getAllEmployees() {
		return employees;
	}

	public Employee getEmployeeById(int id) {
		return employees.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
	}

	public void addEmployee(Employee employee) {
		employees.add(employee);
	}
}
