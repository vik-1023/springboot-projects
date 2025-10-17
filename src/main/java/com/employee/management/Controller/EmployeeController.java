package com.employee.management.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.management.Entity.Employee;
import com.employee.management.Service.EmployeeServiceImpl;

@RestController
@RequestMapping("api/employee")
public class EmployeeController {
	
private final EmployeeServiceImpl employeeServiceImpl;

EmployeeController(EmployeeServiceImpl employeeServiceImpl){
	this.employeeServiceImpl=employeeServiceImpl;
}

@PostMapping("/create")
public ResponseEntity<Employee>addEmployee(@RequestBody Employee employee){
	return ResponseEntity.status(201).body(employeeServiceImpl.createEmployee(employee));
}

@GetMapping("/getEmployees")
public ResponseEntity<List<Employee>>getAllEmployees(){
	return ResponseEntity.ok(employeeServiceImpl.getAllEmployee());
}

@GetMapping("/getEmployeeById/{id}")
public ResponseEntity<Employee>getEmployeeUsingId(@PathVariable Long id){
	return ResponseEntity.ok(employeeServiceImpl.getEmployeeById(id));
}

@PutMapping("/update/{id}")
public ResponseEntity<String>UpdateEmployeeById(@RequestBody Employee employee,@PathVariable Long id){
	employeeServiceImpl.updateEmployee(employee, id);
	return ResponseEntity.ok("Employee Updated SuccessFully");
}
@DeleteMapping("/delete/{id}")
public ResponseEntity<String>deleteEmployeeById(@PathVariable Long id){
	employeeServiceImpl.deleteEmployee(id);
	return ResponseEntity.ok("Employee Deleted SuccessFully");
}

}
