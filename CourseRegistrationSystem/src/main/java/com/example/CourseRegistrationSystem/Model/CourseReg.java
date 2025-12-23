package com.example.CourseRegistrationSystem.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class CourseReg {

    @Id
    private int regId;

    private String studentName;

    private String courseName; // store course name directly

}