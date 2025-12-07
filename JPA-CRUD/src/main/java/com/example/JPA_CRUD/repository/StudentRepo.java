package com.example.JPA_CRUD.repository;

import com.example.JPA_CRUD.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
    List<Student> findByDepartment(String department);
    @Query(nativeQuery = true,
            value="SELECT * FROM student WHERE gender =:gender AND department =:department")
    List<Student> findByGenderAndDept(
            @Param("gender") String gender,
            @Param("department") String dept
    );
}
