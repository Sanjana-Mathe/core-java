package com.employee.demo.controller;

import com.employee.demo.entity.Employee;
import com.employee.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//Get, Post, Patch, Update, Delete, Put
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {

        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<Employee> getAll() {

        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {

        return service.getById(id);
    }

    // POST - add new data
    @PostMapping
    public Employee save(@RequestBody Employee e) {

        return service.save(e);
    }

    // PUT (full update)
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {

        return service.update(id, e);
    }






    // PATCH (partial update)
    @PatchMapping("/{id}")
    public Employee patch(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Employee emp = service.getById(id);

        if (updates.containsKey("name"))
            emp.setName((String) updates.get("name"));

        if (updates.containsKey("salary"))
            emp.setSalary(Double.parseDouble(updates.get("salary").toString()));

        if (updates.containsKey("age"))
            emp.setAge((Integer) updates.get("age"));

        if (updates.containsKey("designation"))
            emp.setDesignation((String) updates.get("designation"));

        return service.save(emp);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted";
    }
}
