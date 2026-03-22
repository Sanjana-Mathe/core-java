package com.example.practice01.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


//@Data - carry getter , setter automatically & constructor also
//@AllArgsConstructor  - create constructor


@Data
@AllArgsConstructor

public class StudentDto {
    private long id;
    private String name;
    private String email;
}
