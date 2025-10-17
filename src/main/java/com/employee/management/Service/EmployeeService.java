package com.employee.management.Service;

import java.util.List;

import com.employee.management.Entity.Employee;


public interface EmployeeService {
	
Employee createEmployee(Employee employee);	
List<Employee>getAllEmployee();
Employee getEmployeeById(Long id);
Employee updateEmployee(Employee employee,Long id);
void deleteEmployee(Long id);

}
