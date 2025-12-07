package com.example.JPA_CRUD.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity // class laam table ah maaridum
public class Student {
    @Id // for primary key
    private int roll_no;
    private String name;
    private String gender;
    private String department;
}
