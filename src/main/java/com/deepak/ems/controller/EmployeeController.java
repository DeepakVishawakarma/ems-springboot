package com.deepak.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.ems.entity.Employee;
import com.deepak.ems.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Home endpoint
    @GetMapping("/")
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("API is running!");
    }

    // Register Employee
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Employee emp) {
        if (emp == null || emp.getEmail() == null || emp.getPassword() == null || emp.getName() == null) {
            return ResponseEntity.badRequest().body("Missing required employee fields.");
        }
        Employee existing = service.findByEmail(emp.getEmail());
        if (existing != null) {
            return ResponseEntity.badRequest().body("Email already registered.");
        }
        service.saveEmployee(emp);
        return ResponseEntity.ok("Registration successful.");
    }

    // Login Employee
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Employee emp) {
        if (emp == null || emp.getEmail() == null || emp.getPassword() == null) {
            return ResponseEntity.badRequest().body("Email and password are required.");
        }
        Employee loggedIn = service.login(emp.getEmail(), emp.getPassword());
        if (loggedIn != null) {
            // return ResponseEntity.ok("Login successful. Welcome, " + loggedIn.getName());
            return ResponseEntity.ok(loggedIn);
        }
        return ResponseEntity.status(401).body("Invalid credentials.");
    }

    // Get all employees
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        List<Employee> employees = service.getAll();
        if (employees == null || employees.isEmpty()) {
            return ResponseEntity.status(404).body("No employees found.");
        }
        return ResponseEntity.ok(employees);
    }

    // Get employee by ID
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().body("Invalid employee ID.");
        }
        Employee emp = service.getById(id);
        if (emp == null) {
            return ResponseEntity.status(404).body("Employee not found.");
        }
        return ResponseEntity.ok(emp);
    }

    // Update employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable int id, @RequestBody Employee emp) {
        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }
        if (emp == null || emp.getEmail() == null || emp.getName() == null) {
            return ResponseEntity.badRequest().build();
        }
        Employee existing = service.getById(id);
        if (existing == null) {
            return ResponseEntity.status(404).build();
        }
        emp.setId(id); // Ensure the ID is set
        service.update(emp);
        Employee updated = service.getById(id); // Fetch updated data
        return ResponseEntity.ok(updated);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        if (id <= 0) {
            return ResponseEntity.badRequest().body("Invalid employee ID.");
        }
        boolean result = service.delete(id);
        if (result) {
            return ResponseEntity.ok("Deleted successfully.");
        }
        return ResponseEntity.status(404).body("Employee not found.");
    }
}