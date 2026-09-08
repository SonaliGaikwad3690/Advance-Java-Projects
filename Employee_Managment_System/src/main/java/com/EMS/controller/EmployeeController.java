package com.EMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EMS.entity.Employee;
import com.EMS.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;


    // =====================================================
    // ADD EMPLOYEE
    // POST /employees/register
    // =====================================================

    @PostMapping("/register")
    public String addEmployee(@RequestBody Employee e) {

        return service.addEmployee(e);
    }


    // =====================================================
    // TOGGLE STATUS
    // PUT /employees/toggle/{id}
    // =====================================================

    @PutMapping("/toggle/{id}")
    public String toggleEmployeeStatus(
            @PathVariable Integer id) {

        return service.toggleEmployeeStatus(id);
    }


    // =====================================================
    // UPDATE EMPLOYEE
    // PUT /employees/update/{id}
    // =====================================================

    @PutMapping("/update/{id}")
    public String updateEmployee(
            @RequestBody Employee e,
            @PathVariable Integer id) {

        return service.updateEmployee(e, id);
    }


    // =====================================================
    // GET SINGLE EMPLOYEE
    // GET /employees/getSingle?id=1
    // =====================================================

    @GetMapping("/getSingle")
    public Employee getSingle(
            @RequestParam Integer id) {

        return service.getSingleEmployee(id);
    }


    // =====================================================
    // GET ALL EMPLOYEES
    // GET /employees/getAll
    // =====================================================

    @GetMapping("/getAll")
    public List<Employee> getAll() {

        return service.getAll();
    }


    // =====================================================
    // GET ACTIVE EMPLOYEES
    // GET /employees/active
    // =====================================================

    @GetMapping("/active")
    public List<Employee> getActiveEmployees() {

        return service.getActiveEmployees();
    }


    // =====================================================
    // GET INACTIVE EMPLOYEES
    // GET /employees/inactive
    // =====================================================

    @GetMapping("/inactive")
    public List<Employee> getInactiveEmployees() {

        return service.getInactiveEmployees();
    }
}