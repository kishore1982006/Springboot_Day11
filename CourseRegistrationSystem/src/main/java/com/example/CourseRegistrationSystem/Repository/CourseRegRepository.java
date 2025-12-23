package com.example.CourseRegistrationSystem.Repository;

import com.example.CourseRegistrationSystem.Model.CourseReg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRegRepository extends JpaRepository<CourseReg, Integer> {


}