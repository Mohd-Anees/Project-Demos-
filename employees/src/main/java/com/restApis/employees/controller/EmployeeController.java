package com.restApis.employees.controller;


import com.restApis.employees.entities.Employee;
import com.restApis.employees.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employees")
//ugjdngtuymtgnhcmmh
//hey hiii how are you jhgdfjijgldfghjdfgkfksdhhfsdbfjkgkf
public class EmployeeController {

@Autowired
private EmployeeService employeeService;

    @GetMapping
    //@RequestMapping("/list")
    //@RequestMapping(path = "/api", method = RequestMethod.GET)
    public List<Employee> getEmployees() {
        return employeeService.getEmployee();
    }

    @PostMapping
    public Employee AddEmployee(@RequestBody Employee employee){
        return employeeService.addEmployees(employee);
    }


    @GetMapping("/{id}")
    public Employee getEmployees(@PathVariable long id) {
        return employeeService.getEmployee(id);
    }

    @PutMapping("/{id}")
  public Employee UpdateEmployee(@RequestBody Employee employee, @PathVariable long id) {
        return employeeService.updateEmployee(employee,id);
    }

    @DeleteMapping("/{id}")
    public String DeleteEmployee(@PathVariable long id) {
        employeeService.deleteById(id);
        return "Deleted successfully";
    }

}


