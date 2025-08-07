package com.deepak.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.ems.dao.EmployeeDao;
import com.deepak.ems.entity.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDao dao;

    public void saveEmployee(Employee emp) {
        dao.save(emp);
    }

    public Employee login(String email, String password) {
        return dao.login(email, password);
    }

    public Employee findByEmail(String email) {
        return dao.findByEmail(email);
    }

    public List<Employee> getAll() {
        return dao.getAll();
    }

    public Employee getById(int id) {
        return dao.getById(id);
    }

    public void update(Employee emp) {
        dao.update(emp);
    }

    public boolean delete(int id) {
        return dao.delete(id);
    }

    public Employee getDelete(int id) {
        return dao.getById(id);
    }
}