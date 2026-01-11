package com.simpleAPI.simpleAPI;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();

    @GetMapping("/students")
    public List<Student> getStudent(){
        students.add(new Student(1,"Avin"));
        students.add(new Student(2,"Krishnadev"));
        return students;
    }
}
