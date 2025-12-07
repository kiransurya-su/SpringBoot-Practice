package com.example.JPA_CRUD.service;

import com.example.JPA_CRUD.model.Student;
import com.example.JPA_CRUD.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;
    public List<Student> getAllStudents()
    {
        return studentRepo.findAll(); // GET(display)
    }

    public void addStudent(Student student) {
        // POST(add)
        studentRepo.save(student); // idhula save new ah add aagum
    }

    public Student getStudentByRno(int rollNo) {
        // GET by Roll Number
        return studentRepo.findById(rollNo).orElse(null);
    }

    public void updateStudent(Student student) {
        // POST (Updating the student)
        studentRepo.save(student); // idhula save method update aagum
    }

    public void deleteStudent(int rollNo) {
        // DELETE (Deleting the student)
        studentRepo.deleteById(rollNo);
    }

    public void clearStudents() {
        // DELETE ALL RECORDS
        studentRepo.deleteAll();
    }

    public List<Student> getStudentByDept(String dept) {
       return studentRepo.findByDepartment(dept);
    }

    public List<Student> getStudentByGenderAndDept(String gender, String dept) {
        return studentRepo.findByGenderAndDept(gender,dept);
    }
}
