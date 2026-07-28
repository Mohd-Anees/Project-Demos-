package com.restApis.employees.services.impl;

import com.restApis.employees.entities.Employee;
import com.restApis.employees.repository.EmployeeRepository;
import com.restApis.employees.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee addEmployees(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployee(long id) {
        return employeeRepository.findById(id).orElseThrow(()->new RuntimeException(("employee not availabe tis id")));
    }

    @Override
    public Employee updateEmployee(Employee employee, long id) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setProfile(employee.getProfile());
        existingEmployee.setAddress(employee.getAddress());

        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteById(long id) {
        employeeRepository.deleteById(id);
    }


}
