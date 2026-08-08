package com.restApis.employees.services;

import com.restApis.employees.dto.request.EmployeeRequest;
import com.restApis.employees.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse addEmployee(EmployeeRequest request);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployeeById(Long id);

    EmployeeResponse updateEmployee(EmployeeRequest request, Long id);

    void deleteEmployee(Long id);

    List<EmployeeResponse> getByName(String name);
}