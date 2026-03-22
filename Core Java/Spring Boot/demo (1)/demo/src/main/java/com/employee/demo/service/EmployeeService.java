package com.employee.demo.service;



import com.employee.demo.entity.Employee;
import com.employee.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;

//    public EmployeeService(EmployeeRepository repo) {
//        this.repo = repo;
//    }

    public List<Employee> getAll() {

        return repo.findAll();
    }



    public Employee getById(Long id) {

        return repo.findById(id).orElse(null);
    }



    public Employee save(Employee e) {
        return repo.save(e);
    }


    public Employee update(Long id, Employee e) {
        Employee old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setName(e.getName());
            old.setSalary(e.getSalary());
            old.setAge(e.getAge());
            old.setDesignation(e.getDesignation());
            return repo.save(old);
        }
        return null;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
