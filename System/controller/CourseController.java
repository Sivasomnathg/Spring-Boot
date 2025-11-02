package com.example.Course.Registration.System.controller;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5500","http://127.0.0.1:5500/"})
public class CourseController {
    @Autowired
    CourseService courseservice;

    @GetMapping("courses")
    public List<Course> availCourse(){
       return courseservice.availCourse();
    }

    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents(){
        return courseservice.enrolledStudents();
    }

    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name, @RequestParam("emailId") String emailId, @RequestParam("courseName") String courseName){
        courseservice.enrollStudents(name,emailId,courseName);
        return "Congratulations "+name+", Successfully enrolled for "+courseName;
    }
}
