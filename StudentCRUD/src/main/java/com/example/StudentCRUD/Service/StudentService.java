package com.example.StudentCRUD.Service;

import com.example.StudentCRUD.Model.Student;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
    List<Student> students = new ArrayList<>(
            Arrays.asList(
                    new Student(1,"Kiran","CSE"),
                    new Student(2,"Surya","CSE")
            )
    );

    public List<Student> getStudents() {
        return students;
    }

    public Student getStudentByRollNo(int rollNo) {
        int index=0;
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRoll_no()==rollNo){
                index=i;
                found=true;
            }
        }
        if(found) return students.get(index);
        return new Student(0,"","");
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public String updateStudent(Student student) {
        int index=0;
        boolean found=false;
        for(int i=0;i<students.size();i+=1){
            if(students.get(i).getRoll_no()==student.getRoll_no()){
                index=i;
                found=true;
                break;
            }
        }
        if(!found) {
            return "No such student exist ";
        }
        else {
            students.set(index, student);
            return "Updated";
        }
    }

    public String deleteStudent(int rollNo) {
        int index=0;
        boolean found=false;
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRoll_no()==rollNo){
                index=i;
                found=true;
                break;
            }
        }
        if(found){
            students.remove(index);
            return "Deleted Sucessfully";
        }else{
            return "No such student exists";
        }
    }
}
