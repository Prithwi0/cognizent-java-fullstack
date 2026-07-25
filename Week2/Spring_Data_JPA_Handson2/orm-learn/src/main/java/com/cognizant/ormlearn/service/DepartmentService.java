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

import com.cognizant.ormlearn.model.Department;
import com.cognizant.ormlearn.repository.DepartmentRepository;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentService.class);
    @Autowired
    private DepartmentRepository departmentRepository;

    @Transactional
    public Department getDepartmentById(int departmentId) {
        LOGGER.debug("Inside getDepartmentById, departmentId={}", (Object)departmentId);
        Optional result = this.departmentRepository.findById(departmentId);
        Department department = (Department)result.get();
        LOGGER.debug("Department loaded: {}", (Object)department.getName());
        LOGGER.debug("Loading employees for department (LAZY fetch)...");
        department.getEmployees().size();
        LOGGER.debug("Employees loaded: count={}", (Object)department.getEmployees().size());
        return department;
    }
}
