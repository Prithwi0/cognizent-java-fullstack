package com.cognizant.springlearn.service;

import com.cognizant.springlearn.Department;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class DepartmentService {

    private static final String DEPARTMENT_XML = "department.xml";

    public ArrayList<Department> getAllDepartments() {
        ApplicationContext context = new ClassPathXmlApplicationContext(DEPARTMENT_XML);
        return context.getBean("departmentList", ArrayList.class);
    }
}
