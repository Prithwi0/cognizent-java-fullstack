/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Employee;
import com.cognizant.ormlearn.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService {
    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeService.class);
    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    public List<Employee> getAllEmployees() {
        LOGGER.debug("Inside getAllEmployees");
        return this.employeeRepository.findAll();
    }

    @Transactional
    public Employee getEmployeeById(int id) {
        LOGGER.debug("Inside getEmployeeById, id={}", (Object)id);
        Optional result = this.employeeRepository.findById(id);
        Employee employee = (Employee)result.get();
        LOGGER.debug("Employee loaded: {}", (Object)employee.getName());
        LOGGER.debug("Loading skills for employee (LAZY fetch)...");
        employee.getSkills().size();
        LOGGER.debug("Skills loaded: count={}", (Object)employee.getSkills().size());
        return employee;
    }
}
