package com.re.employeemanagement.configuration;

import com.re.employeemanagement.entity.Employee;
import com.re.employeemanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        employeeRepository.save(Employee.builder().fullName("Nguyen Van A").department("Engineering").salary(15000000.0).build());
        employeeRepository.save(Employee.builder().fullName("Tran Thi B").department("Human Resources").salary(12000000.0).build());
        log.info("===== Sample data initialized =====");
    }
}
