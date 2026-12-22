package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo repo;

    // READ
    public List<Student> viewStudents() {
        return repo.findAll();
    }

    // CREATE
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // UPDATE
    public Student updateStudent(Integer id, Student student) {

        Student existingStudent = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setUserName(student.getUserName());
        existingStudent.setPassword(student.getPassword());

        // Update inherited Person fields
        existingStudent.setFname(student.getFname());
        existingStudent.setLname(student.getLname());
        existingStudent.setPhoneNo(student.getPhoneNo());
        existingStudent.setDob(student.getDob());
        existingStudent.setAddress(student.getAddress());
        existingStudent.setEmail(student.getEmail());

        return repo.save(existingStudent);
    }

    // DELETE
    public void deleteStudent(Integer id) {
        repo.deleteById(id);
    }
}
