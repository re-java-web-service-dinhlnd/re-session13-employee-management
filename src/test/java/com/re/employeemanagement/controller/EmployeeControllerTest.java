package com.re.employeemanagement.controller;

import com.re.employeemanagement.dto.request.EmployeeRequest;
import com.re.employeemanagement.dto.response.EmployeeResponse;
import com.re.employeemanagement.exception.ResourceNotFoundException;
import com.re.employeemanagement.service.EmployeeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    // Test 1: GET /api/employees – trả về HTTP 200 và danh sách JSON.
    @Test
    @DisplayName("Lấy tất cả: Trả về HTTP 200 và danh sách JSON")
    void getAllEmployees_ReturnsListAndStatus200() throws Exception {
        EmployeeResponse emp = EmployeeResponse.builder().id(1L).fullName("A").department("IT").salary(10.0).build();
        when(employeeService.getAllEmployees()).thenReturn(List.of(emp));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.length()").value(1))
                .andExpect(jsonPath("$.data[0].fullName").value("A"));
    }

    // Test 2: GET /api/employees/{id} – trả về HTTP 200 khi tìm thấy.
    @Test
    @DisplayName("Tìm theo ID: Trả về HTTP 200 khi tìm thấy")
    void getEmployeeById_Found_ReturnsStatus200() throws Exception {
        EmployeeResponse emp = EmployeeResponse.builder().id(1L).fullName("A").department("IT").salary(10.0).build();
        when(employeeService.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.fullName").value("A"));
    }

    // Test 3: GET /api/employees/{id} – trả về HTTP 404 khi không tìm thấy.
    @Test
    @DisplayName("Tìm theo ID: Trả về HTTP 404 khi không tìm thấy")
    void getEmployeeById_NotFound_ReturnsStatus404() throws Exception {
        when(employeeService.getEmployeeById(99L))
                .thenThrow(new ResourceNotFoundException("Employee not found with id: 99"));

        mockMvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.message").value("Employee not found with id: 99"))
                .andExpect(jsonPath("$.data").doesNotExist()); // Đảm bảo field data không xuất hiện
    }

    // Test 4: POST /api/employees – trả về HTTP 201 sau khi tạo thành công.
    @Test
    @DisplayName("Thêm mới: Trả về HTTP 201 sau khi tạo thành công")
    void addEmployee_ReturnsStatus201() throws Exception {
        EmployeeRequest request = new EmployeeRequest();
        request.setFullName("Test User");
        request.setDepartment("IT");
        request.setSalary(100.0);

        EmployeeResponse response = EmployeeResponse.builder().id(1L).fullName("Test User").department("IT").salary(100.0).build();

        when(employeeService.addEmployee(any(EmployeeRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(201))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.fullName").value("Test User"));
    }
}