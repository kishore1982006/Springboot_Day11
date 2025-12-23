package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.CourseReg;
import com.example.CourseRegistrationSystem.Repository.CourseRegRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegService {
    @Autowired
    CourseRegRepository crr;
    public List<CourseReg> getCoursereg(){
        return crr.findAll();
    }

    public void addCoursereg(CourseReg ctur){
        crr.save(ctur);
    }

}