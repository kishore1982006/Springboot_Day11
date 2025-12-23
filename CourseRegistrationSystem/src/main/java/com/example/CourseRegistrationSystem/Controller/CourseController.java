package com.example.CourseRegistrationSystem.Controller;


import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class CourseController {

    @Autowired
    CourseService s;

    @GetMapping("Courses")
    public List<Course> getAllCourses(){
        return s.getAllCourses();
    }

    @PostMapping("Courses")
    public  String addStudent(@RequestBody Course cr){
        s.addCourses(cr);
        return "added";
    }
    @GetMapping("Courses/{Cid}")
    public Optional<Course> getCourseById(@PathVariable("Cid") Long Cid){
        return s.getCoursesById(Cid);
    }

    @PutMapping("Courses")
    public String updateString(@RequestBody Course cr){
        s.updateCourse(cr);
        return "updated";
    }

    @DeleteMapping("Courses/{Cid}")
    public String deleteCourse(@PathVariable Long Cid){
        s.deleteCourses(Cid);
        return "Deleted";
    }
    @DeleteMapping("/Courses/clear")
    public String deleteAllCourses(){
        s.deleteAllStudent();
        return "All Courses Are Deleted";
    }
}
