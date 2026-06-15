package com.re.employeemanagement.service;

import com.re.employeemanagement.dto.request.EmployeeRequest;
import com.re.employeemanagement.dto.response.EmployeeResponse;
import com.re.employeemanagement.entity.Employee;
import com.re.employeemanagement.exception.ResourceNotFoundException;
import com.re.employeemanagement.mapper.EmployeeMapper;
import com.re.employeemanagement.repository.EmployeeRepository;
import com.re.employeemanagement.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    @DisplayName("Lấy danh sách nhân viên thành công")
    void getAllEmployees_ReturnList() {
        Employee emp = Employee.builder().id(1L).fullName("A").department("IT").salary(10.0).build();
        EmployeeResponse dto = EmployeeResponse.builder().id(1L).fullName("A").department("IT").salary(10.0).build();

        when(employeeRepository.findAll()).thenReturn(List.of(emp));
        when(employeeMapper.toResponse(emp)).thenReturn(dto);

        List<EmployeeResponse> result = employeeService.getAllEmployees();

        assertEquals(1, result.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Tìm theo ID nhân viên thành công")
    void getById_Found(){
        Employee emp = Employee.builder().id(1L).fullName("A").build();
        EmployeeResponse dto = EmployeeResponse.builder().id(1L).fullName("A").build();

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));
        when(employeeMapper.toResponse(emp)).thenReturn(dto);

        EmployeeResponse result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("A", result.getFullName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Tìm theo ID nhân viên thất bại")
    void getById_NotFound_ThrowException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(99L));
        verify(employeeRepository, times(1)).findById(99L);
    }

    @Test
    void addEmployee_Success() {
        EmployeeRequest request = new EmployeeRequest();
        request.setFullName("A");

        Employee empToSave = Employee.builder().fullName("A").build();
        Employee savedEmp = Employee.builder().id(1L).fullName("A").build();
        EmployeeResponse dto = EmployeeResponse.builder().id(1L).fullName("A").build();

        when(employeeMapper.toEntity(request)).thenReturn(empToSave);
        when(employeeRepository.save(empToSave)).thenReturn(savedEmp);
        when(employeeMapper.toResponse(savedEmp)).thenReturn(dto);

        EmployeeResponse result = employeeService.addEmployee(request);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(employeeRepository, times(1)).save(empToSave);
    }


    @Test
    void deleteEmployee_RemovesCorrectElement() {
        Employee emp = Employee.builder().id(1L).fullName("A").build();

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));
        doNothing().when(employeeRepository).delete(emp);

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).delete(emp);
    }
}
