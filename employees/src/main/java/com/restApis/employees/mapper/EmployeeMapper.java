package com.restApis.employees.mapper;

import com.restApis.employees.dto.request.EmployeeRequest;
import com.restApis.employees.dto.response.EmployeeResponse;
import com.restApis.employees.entities.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // EmployeeRequest DTO -> Employee Entity
    public Employee toEntity(EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setProfile(request.getProfile());
        employee.setAddress(request.getAddress());

        return employee;
    }

    // Employee Entity -> EmployeeResponse DTO
    public EmployeeResponse toResponse(Employee employee) {

        EmployeeResponse response = new EmployeeResponse();

        response.setId(employee.getId());
        response.setName(employee.getName());
        response.setEmail(employee.getEmail());
        response.setProfile(employee.getProfile());
        response.setAddress(employee.getAddress());

        return response;
    }
}