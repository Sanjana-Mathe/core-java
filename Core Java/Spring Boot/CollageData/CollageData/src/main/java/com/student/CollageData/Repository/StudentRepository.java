package com.student.CollageData.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.CollageData.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}