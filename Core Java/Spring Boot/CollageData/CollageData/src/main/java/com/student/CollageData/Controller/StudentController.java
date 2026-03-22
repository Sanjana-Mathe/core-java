package com.student.CollageData.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.student.CollageData.Entity.Student;
import com.student.CollageData.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/all")
    public List<Student> getStudents(){
        return service.getAllStudents();
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student){
        return service.saveStudent(student);
    }
}