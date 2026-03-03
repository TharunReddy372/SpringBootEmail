package com.example.service;

import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository repository;

	private final EmailService emailService;

	public EmployeeService(EmployeeRepository repository, EmailService emailService) {
		this.repository = repository;
		this.emailService = emailService;
	}

	public Employee createEmployee(Employee employee) {

		Employee savedEmployee = repository.save(employee);

		emailService.sendWelcomeEmail(savedEmployee);

		return savedEmployee;
	}

}
