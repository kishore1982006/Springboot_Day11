package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    CourseRepository crc;
    public List<Course> getAllCourses() {
        return crc.findAll();
    }

    public void addCourses(Course cr) {
        crc.save(cr);
    }

    public Optional<Course> getCoursesById(Long Cid) {
        return crc.findById(Cid);
    }

    public void updateCourse(Course cr) {
        crc.save(cr);
    }

    public void deleteCourses(Long Cid) {
        crc.deleteById(Cid);
    }

    public void deleteAllStudent() {
        crc.deleteAll();
    }
}
