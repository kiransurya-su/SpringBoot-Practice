package com.example.GetPost.Controller;

import com.example.GetPost.Model.Student;
import com.example.GetPost.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5500")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/students")
    public List<Student> getAllStudents(){
      return studentService.getAllStudents();
    }

    @PostMapping("/add/student")
    public void addStudent(@RequestParam("roll_no") int rollNo,
                           @RequestParam("name") String name,
                           @RequestParam("department") String dept,
                            @RequestParam("gender") char gender){
        studentService.addStudent(rollNo,name,dept,gender);
    }
}
