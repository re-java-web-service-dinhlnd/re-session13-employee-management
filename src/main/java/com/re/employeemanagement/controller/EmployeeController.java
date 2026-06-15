package com.re.employeemanagement.controller;

import com.re.employeemanagement.dto.request.EmployeeRequest;
import com.re.employeemanagement.dto.response.ApiResponse;
import com.re.employeemanagement.dto.response.EmployeeResponse;
import com.re.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponse>>> getAllEmployee(){
        log.info("GET /api/employees called");

        return ResponseEntity.ok(ApiResponse.<List<EmployeeResponse>>builder()
                .code(HttpStatus.OK.value())
                .message("success")
                .data(employeeService.getAllEmployees())
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(@PathVariable Long id){
        log.info("GET /api/employees/{} called", id);

        return ResponseEntity.ok(ApiResponse.<EmployeeResponse>builder()
                .code(HttpStatus.OK.value())
                .message("success")
                .data(employeeService.getEmployeeById(id))
                .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> addEmployee(@Valid @RequestBody EmployeeRequest request){
        log.info("POST /api/employees called");

        EmployeeResponse createdEmployee = employeeService.addEmployee(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("{/id}")
                .buildAndExpand(createdEmployee.getId())
                .toUri();

        return ResponseEntity.created(location)
                .body(ApiResponse.<EmployeeResponse>builder()
                        .code(HttpStatus.CREATED.value())
                        .message("Employee created successfully")
                        .data(createdEmployee)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request
    ){
        log.info("PUT /api/employees/{} called", id);

        return ResponseEntity.ok(ApiResponse.<EmployeeResponse>builder()
                .code(HttpStatus.OK.value())
                .message("Employee updated successfully")
                .data(employeeService.updateEmployee(id,request))
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id){
        log.info("DELETE /api/employees/{} called", id);

        return ResponseEntity.noContent().build();
    }
}
