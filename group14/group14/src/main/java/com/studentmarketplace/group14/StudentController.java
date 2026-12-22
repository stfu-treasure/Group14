package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    //Read
    @GetMapping("/students")//Read
    public List<Student> viewStudents() {
        return service.viewStudents();
    }

    // CREATE
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    //UPDATE
    @PostMapping("/students/{id}")
    public Student updateStudent(@PathVariable Integer Id,
                                 @RequestBody Student student){
        return service.updateStudent(Id, student);
    }

    //Delete
    @DeleteMapping("/student/{id}")
    public void deleteStudent (@PathVariable Integer Id){
    service.deleteStudent(Id);
    }
}