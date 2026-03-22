package com.example.practice01.Controller;


import com.example.practice01.dto.StudentDto;
import com.example.practice01.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class StudentController{

    @GetMapping("/sam")
    public StudentDto getstudent() {
        return new StudentDto(40, "Ajay", "Ajay@");
    }
}