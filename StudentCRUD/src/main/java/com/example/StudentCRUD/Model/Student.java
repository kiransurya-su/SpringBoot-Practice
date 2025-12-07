package com.example.StudentCRUD.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    private int roll_no;
    private String name;
    private String technology;

}
