package com.example.GetPost.Service;

import com.example.GetPost.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
    List<Student> students = new ArrayList<>(
            Arrays.asList(new Student(1,"Abhinav","CSE",'M'),
                    new Student(58,"Kiran Surya","CSE",'M'),
                    new Student(5,"Akashkumar","CSE",'M')

            )
    );
    public List<Student> getAllStudents() {
        return students;
    }

    public void addStudent(int rollNo, String name, String dept, char gender) {
        Student student = new Student(rollNo,name,dept,gender);
        students.add(student);
    }
}
