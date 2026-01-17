package com.apacheCamel.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

import com.apacheCamel.bean.Employee;
import com.apacheCamel.service.EmployeeService;


@Component
public class EmployeeRoutes extends RouteBuilder {

	private final EmployeeService employeeService;

	public EmployeeRoutes(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@Override
	public void configure() throws Exception {
		rest("/employees")
		.get()
		.to("direct:getAllEmployees");

		// Route to fetch employee by ID
		rest("/employees/{id}")
		.get()
		.to("direct:getEmployeeById");

		// Route to add a new employee
		rest("/employees")
		.post()
		.type(Employee.class)
		.to("direct:addEmployee");

		// Define the direct routes
		//		from("direct:getAllEmployees")
		//		.setBody(() -> employeeService.getAllEmployees());

		from("direct:getEmployeeById")
		.process(exchange -> {
			String id = exchange.getIn().getHeader("id", String.class);
			Employee employee = employeeService.getEmployeeById(Integer.parseInt(id));
			exchange.getIn().setBody(employee);
		});

		from("direct:addEmployee")
		.process(exchange -> {
			Employee employee = exchange.getIn().getBody(Employee.class);
			employeeService.addEmployee(employee);
			exchange.getIn().setBody("Employee added successfully");
		});

	}
}
