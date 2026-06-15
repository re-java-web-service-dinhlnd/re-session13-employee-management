package com.re.employeemanagement.mapper;

import com.re.employeemanagement.dto.request.EmployeeRequest;
import com.re.employeemanagement.dto.response.EmployeeResponse;
import com.re.employeemanagement.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeRequest request){
        if(request == null) return null;

        return Employee.builder()
                .fullName(request.getFullName())
                .department(request.getDepartment())
                .salary(request.getSalary())
                .build();
    }

    public EmployeeResponse toResponse(Employee employee){
        if (employee == null) return null;

        return EmployeeResponse.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .build();
    }
}
