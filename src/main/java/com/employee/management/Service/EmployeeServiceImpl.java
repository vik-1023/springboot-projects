package com.employee.management.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.employee.management.Entity.Employee;
import com.employee.management.Repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee createEmployee(Employee employee) {

		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployee() {

		return employeeRepository.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		return emp;
	}

	@Override
	public Employee updateEmployee(Employee employee, Long id) {
		Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee Not found"));
		emp.setDepartment(employee.getDepartment());
		emp.setEmail(employee.getEmail());
		emp.setFirstName(employee.getFirstName());
		emp.setJoinDate(employee.getJoinDate());
		emp.setLastName(employee.getLastName());
		return employeeRepository.save(emp);
	}

	@Override
	public void deleteEmployee(Long id) {
		if (!employeeRepository.existsById(id)) {
			System.out.print("Employee Not found");
			return;
		}

		employeeRepository.deleteById(id);

	}

}
