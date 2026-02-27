package com.example.demo.controlers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.modelorenttity.Employee;
import com.example.demo.services.MyService;

@RestController
@RequestMapping("/employee")
public class MyControler {

    @Autowired
    private MyService service;

    // GET all employees
    @GetMapping
    public List<Employee> getAllEmployee() {
        return service.getAllEmployee();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return service.getEmployeebyID(id);
    }

    // POST
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    // PUT
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee updateEmployee) {
        return service.updateEmployee(id, updateEmployee);
    }

    // DELETE by ID
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }

    // DELETE all
    @DeleteMapping
    public String deleteAllEmployee() {
        return service.deleteAllEmployee();
    }
}