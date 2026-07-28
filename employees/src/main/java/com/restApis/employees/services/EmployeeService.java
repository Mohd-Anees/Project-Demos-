package com.restApis.employees.services;

import com.restApis.employees.entities.Employee;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
@Service
public interface EmployeeService {
    List<Employee> getEmployee();

   public Employee addEmployees(Employee employee);
   public Employee getEmployee(@PathVariable long id);

    Employee updateEmployee(Employee employee, long id);

    void deleteById(long id);
}
