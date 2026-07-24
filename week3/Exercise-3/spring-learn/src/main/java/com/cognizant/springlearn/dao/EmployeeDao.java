package com.cognizant.springlearn.dao;

import com.cognizant.springlearn.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class EmployeeDao {
    private static final String EMPLOYEE_XML = "employee.xml";

    public ArrayList<Employee> getAllEmployees() {
        ApplicationContext context = new ClassPathXmlApplicationContext(EMPLOYEE_XML);
        return context.getBean("employeeList", ArrayList.class);
    }
}
