package com.restApis.employees.services.impl;

import com.restApis.employees.dto.request.EmployeeRequest;
import com.restApis.employees.dto.response.EmployeeResponse;
import com.restApis.employees.entities.Employee;
import com.restApis.employees.exception.ResourceNotFoundException;
import com.restApis.employees.mapper.EmployeeMapper;
import com.restApis.employees.repository.EmployeeRepository;
import com.restApis.employees.services.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public EmployeeResponse addEmployee(EmployeeRequest request) {

        Employee employee = employeeMapper.toEntity(request);

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponse(savedEmployee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));

        return employeeMapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(EmployeeRequest request, Long id) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        existingEmployee.setName(request.getName());
        existingEmployee.setEmail(request.getEmail());
        existingEmployee.setProfile(request.getProfile());
        existingEmployee.setAddress(request.getAddress());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return employeeMapper.toResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        employeeRepository.delete(existingEmployee);
    }


    @Override
    public List<EmployeeResponse> getByName(String name) {

        List<Employee> employees =
                employeeRepository.findByNameContainingIgnoreCase(name);

        return employees.stream()
                .map(employeeMapper::toResponse)
                .toList();
    }
}