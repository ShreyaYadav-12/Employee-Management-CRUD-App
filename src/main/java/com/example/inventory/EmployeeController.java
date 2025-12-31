package com.example.inventory;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private List<Employee> employees = new ArrayList<>();
    private int idCounter = 1;

    // POST /employees
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        employee.setId(idCounter++);
        employees.add(employee);
        return "Employee added successfully";
    }

    // GET /employees
    @GetMapping
    public List<Employee> getEmployees() {
        return employees;
    }

    // PUT /employees/{id}
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee updatedEmployee) {

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setEmployeeName(updatedEmployee.getEmployeeName());
                emp.setDepartment(updatedEmployee.getDepartment());
                return "Employee updated successfully";
            }
        }
        return "Employee not found";
    }

    // DELETE /employees/{id}
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                employees.remove(emp);
                return "Employee deleted successfully";
            }
        }
        return "Employee not found";
    }
}
