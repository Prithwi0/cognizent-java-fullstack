/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.boot.SpringApplication
 *  org.springframework.boot.autoconfigure.SpringBootApplication
 *  org.springframework.context.ConfigurableApplicationContext
 */
package com.cognizant.ormlearn;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.model.Department;
import com.cognizant.ormlearn.model.Employee;
import com.cognizant.ormlearn.model.Skill;
import com.cognizant.ormlearn.model.Stock;
import com.cognizant.ormlearn.service.CountryService;
import com.cognizant.ormlearn.service.DepartmentService;
import com.cognizant.ormlearn.service.EmployeeService;
import com.cognizant.ormlearn.service.StockService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class OrmLearnApplication {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrmLearnApplication.class);
    private static CountryService countryService;
    private static StockService stockService;
    private static EmployeeService employeeService;
    private static DepartmentService departmentService;

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(OrmLearnApplication.class, (String[])args);
        countryService = (CountryService)context.getBean(CountryService.class);
        stockService = (StockService)context.getBean(StockService.class);
        employeeService = (EmployeeService)context.getBean(EmployeeService.class);
        departmentService = (DepartmentService)context.getBean(DepartmentService.class);
        LOGGER.info("Inside main");
        OrmLearnApplication.testGetEmployeeSkills();
    }

    private static void testSearchCountries() {
        LOGGER.info("Start testSearchCountries");
        List<Country> countries = countryService.searchCountries("ia");
        LOGGER.debug("count={}", (Object)countries.size());
        LOGGER.info("End testSearchCountries");
    }

    private static void testGetSortedCountries() {
        LOGGER.info("Start testGetSortedCountries");
        List<Country> countries = countryService.getSortedCountries();
        LOGGER.debug("count={}", (Object)countries.size());
        LOGGER.info("End testGetSortedCountries");
    }

    private static void testFindCountriesStartingWith() {
        LOGGER.info("Start testFindCountriesStartingWith");
        List<Country> countries = countryService.findCountriesStartingWith("A");
        LOGGER.debug("count={}", (Object)countries.size());
        LOGGER.info("End testFindCountriesStartingWith");
    }

    private static void testGetAllStocksByCode() {
        LOGGER.info("Start testGetAllStocksByCode");
        List<Stock> stocks = stockService.getAllStocksByCode("FB");
        LOGGER.debug("FB count={}", (Object)stocks.size());
        LOGGER.info("End testGetAllStocksByCode");
    }

    private static void testGetStocksInDateRange() {
        LOGGER.info("Start testGetStocksInDateRange");
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse("2018-01-01");
            Date endDate = sdf.parse("2018-01-05");
            List<Stock> stocks = stockService.getStocksInDateRange("GOOGL", startDate, endDate);
            LOGGER.debug("GOOGL count={}", (Object)stocks.size());
        }
        catch (ParseException e) {
            LOGGER.error("Date parse error: {}", (Object)e.getMessage());
        }
        LOGGER.info("End testGetStocksInDateRange");
    }

    private static void testGetStocksAboveOpenPrice() {
        LOGGER.info("Start testGetStocksAboveOpenPrice");
        List<Stock> stocks = stockService.getStocksAboveOpenPrice(1000.0);
        LOGGER.debug("count={}", (Object)stocks.size());
        LOGGER.info("End testGetStocksAboveOpenPrice");
    }

    private static void testGetAllEmployees() {
        LOGGER.info("Start testGetAllEmployees");
        List<Employee> employees = employeeService.getAllEmployees();
        LOGGER.debug("Total: {}", (Object)employees.size());
        for (Employee e : employees) {
            LOGGER.debug("Employee: {} | Dept: {}", (Object)e.getName(), (Object)e.getDepartment().getName());
        }
        LOGGER.info("End testGetAllEmployees");
    }

    private static void testGetDepartmentById() {
        LOGGER.info("Start testGetDepartmentById");
        Department department = departmentService.getDepartmentById(3);
        LOGGER.debug("Department: {}", (Object)department.getName());
        for (Employee e : department.getEmployees()) {
            LOGGER.debug("  Employee: {}", (Object)e.getName());
        }
        LOGGER.info("End testGetDepartmentById");
    }

    private static void testGetEmployeeSkills() {
        LOGGER.info("Start testGetEmployeeSkills");
        LOGGER.debug("--- Employee 1: Alice Johnson ---");
        Employee alice = employeeService.getEmployeeById(1);
        LOGGER.debug("Employee: {} | Department: {}", (Object)alice.getName(), (Object)alice.getDepartment().getName());
        List<Skill> aliceSkills = alice.getSkills();
        LOGGER.debug("Skills count: {}", (Object)aliceSkills.size());
        for (Skill skill : aliceSkills) {
            LOGGER.debug("  Skill: {}", (Object)skill.getName());
        }
        LOGGER.debug("--- Employee 6: Frank Miller ---");
        Employee frank = employeeService.getEmployeeById(6);
        LOGGER.debug("Employee: {} | Department: {}", (Object)frank.getName(), (Object)frank.getDepartment().getName());
        List<Skill> frankSkills = frank.getSkills();
        LOGGER.debug("Skills count: {}", (Object)frankSkills.size());
        for (Skill skill : frankSkills) {
            LOGGER.debug("  Skill: {}", (Object)skill.getName());
        }
        LOGGER.info("End testGetEmployeeSkills");
    }
}
