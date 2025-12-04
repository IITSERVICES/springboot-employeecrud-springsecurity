package com.iits.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iits.main.entity.Employee;
import com.iits.main.exception.EmployeeNotFoundException;
import com.iits.main.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository repo;

	public Employee save(Employee employee) {
		return repo.save(employee);
	}

	public List<Employee> getAll() {
		return repo.findAll();
	}

	public Employee getById(Long id) {
		 return repo.findById(id)
		        .orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found With ID: " + id));
	}

	public Employee update(Long id, Employee e) {
		Employee emp = repo.findById(id).orElseThrow();
		emp.setName(e.getName());
		emp.setSalary(e.getSalary());
		return repo.save(emp);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}
