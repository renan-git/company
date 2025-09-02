package com.company.api.config;

import com.company.api.entities.Department;
import com.company.api.entities.Employee;
import com.company.api.repositories.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import com.company.api.repositories.EmployeeRepository;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) throws Exception {

        Department d1 = new Department(null, "HR");
        Department d2 = new Department(null, "Developers");

        departmentRepository.saveAll(Arrays.asList(d1, d2));

        Employee e1 = new Employee(null, "Alex Green","Downtown Street 31, Amsterdam", LocalDate.of(2022, 8, 10), 1200.00, "alex@gmail.com", d1);
        Employee e2 = new Employee(null, "Maria Brown", "Avenida Paulista 1000, São Paulo", LocalDate.of(2021, 3, 5), 3500.00, "maria.brown@gmail.com", d2);

        employeeRepository.saveAll(Arrays.asList(e1,e2));



    }
}
