package com.re.employeemanagement.service.impl;

import com.re.employeemanagement.dto.request.EmployeeRequest;
import com.re.employeemanagement.dto.response.EmployeeResponse;
import com.re.employeemanagement.entity.Employee;
import com.re.employeemanagement.exception.ResourceNotFoundException;
import com.re.employeemanagement.mapper.EmployeeMapper;
import com.re.employeemanagement.repository.EmployeeRepository;
import com.re.employeemanagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        log.info("Fetching all Employees");

        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        return employeeMapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse addEmployee(EmployeeRequest request) {
        log.info("Adding new employee: {}", request.getFullName());

        Employee employee = employeeMapper.toEntity(request);

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        existingEmployee.setFullName(request.getFullName());
        existingEmployee.setDepartment(request.getDepartment());
        existingEmployee.setSalary(request.getSalary());

        log.info("Updating employee with id: {}", id);

        return employeeMapper.toResponse(employeeRepository.save(existingEmployee));
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        log.info("Deleting employee with id: {}", id);

        employeeRepository.delete(employee);
    }
}
