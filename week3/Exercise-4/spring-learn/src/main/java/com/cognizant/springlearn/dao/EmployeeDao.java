package com.cognizant.springlearn.dao;

import com.cognizant.springlearn.Employee;
import com.cognizant.springlearn.exception.EmployeeNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class EmployeeDao {

    private final List<Employee> employees = new CopyOnWriteArrayList<>(List.of(
            createSampleEmployee(1, "Alice"),
            createSampleEmployee(2, "Bob"),
            createSampleEmployee(3, "Charlie")
    ));

    public List<Employee> getAllEmployees() {
        return List.copyOf(employees);
    }

    public Optional<Employee> getEmployeeById(Integer id) {
        return employees.stream().filter(employee -> employee.getId().equals(id)).findFirst();
    }

    public Employee updateEmployee(Employee employee) {
        Optional<Employee> existing = getEmployeeById(employee.getId());
        if (existing.isEmpty()) {
            throw new EmployeeNotFoundException(employee.getId());
        }
        Employee current = existing.get();
        current.setName(employee.getName());
        current.setSalary(employee.getSalary());
        current.setPermanent(employee.getPermanent());
        current.setDateOfBirth(employee.getDateOfBirth());
        current.setDepartment(employee.getDepartment());
        current.setSkills(employee.getSkills());
        return current;
    }

    public void deleteEmployee(Integer id) {
        boolean removed = employees.removeIf(e -> e.getId().equals(id));
        if (!removed) {
            throw new EmployeeNotFoundException(id);
        }
    }

    private static Employee createSampleEmployee(int id, String name) {
        Employee employee = new Employee();
        employee.setId(id);
        employee.setName(name);
        employee.setSalary(1000.0);
        employee.setPermanent(true);
        employee.setDateOfBirth(new java.util.Date());
        employee.setDepartment(new com.cognizant.springlearn.Department());
        employee.getDepartment().setId(1);
        employee.getDepartment().setName("HR");
        employee.setSkills(List.of());
        return employee;
    }
}
