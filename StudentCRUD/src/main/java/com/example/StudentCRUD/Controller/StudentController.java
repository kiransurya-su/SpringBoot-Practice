package com.example.StudentCRUD.Controller;

import com.example.StudentCRUD.Model.Student;
import com.example.StudentCRUD.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("students")
    public List<Student> getStudents(){
        return studentService.getStudents();
    }

    @GetMapping("students/{roll_no}")
    public Student getStudentByRollNo(@PathVariable("roll_no") int roll_no){
        return studentService.getStudentByRollNo(roll_no);
    }

    @PostMapping("students")
    public String addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return "Success";
    }

    @PutMapping("students")
    public String updateStudent(@RequestBody Student student){
        return studentService.updateStudent(student);
//        return "Updated";
    }


    @DeleteMapping("students/{roll_no}")
    public String deleteStudent(@PathVariable("roll_no") int rollNo){
        return studentService.deleteStudent(rollNo);
    }
}
