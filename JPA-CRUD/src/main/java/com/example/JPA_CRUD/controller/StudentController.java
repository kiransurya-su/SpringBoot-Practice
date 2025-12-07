package com.example.JPA_CRUD.controller;

import com.example.JPA_CRUD.model.Student;
import com.example.JPA_CRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("students")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping("students")
    public ResponseEntity<String> addStudent(@RequestBody Student student)
    {
        studentService.addStudent(student);
        return new ResponseEntity<>("Added",HttpStatus.CREATED);
    }

    @GetMapping("/students/{roll_no}")
    public ResponseEntity<Student> getStudentByRno(@PathVariable("roll_no") int rollNo){
        Student student =  studentService.getStudentByRno(rollNo);
        if(student==null){
            return new ResponseEntity<>(student, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student,HttpStatus.OK);
    }
    @PutMapping("students")
    public String updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Student Updated!";
    }

    @DeleteMapping("students/{roll_no}")
    public String deleteStudent(@PathVariable("roll_no") int rollNo){
        studentService.deleteStudent(rollNo);
        return "Deleted sucessfully";
    }


    // Delete all attributes
    @DeleteMapping("students/clearall")
    public String clearAll(){
        studentService.clearStudents();
        return "All student records are cleared";
    }
    @GetMapping("students/dept/{department}")
    public List<Student> getStudentByDept(@PathVariable("department") String dept){
        return studentService.getStudentByDept(dept);
    }

    @PostMapping("students/filter")
    public List<Student> getStudentByGenderAndDept(@RequestParam("gender") String gender,@RequestParam("department") String dept){
        return studentService.getStudentByGenderAndDept(gender,dept);
    }
}
