package com.cognizant.springlearn.controller;

import com.cognizant.springlearn.Department;
import com.cognizant.springlearn.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class DepartmentController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        LOGGER.info("START");
        this.departmentService = departmentService;
        LOGGER.info("END");
    }

    @RequestMapping("/departments")
    public ArrayList<Department> getAllDepartments() {
        LOGGER.info("START");
        ArrayList<Department> departments = departmentService.getAllDepartments();
        LOGGER.debug("Departments: {}", departments);
        LOGGER.info("END");
        return departments;
    }
}
