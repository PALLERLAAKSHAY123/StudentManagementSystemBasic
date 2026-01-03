package com.example.studentManage.controller;

import com.example.studentManage.models.Student;
import com.example.studentManage.Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);

    }
    @GetMapping
    public List<Student> getAllStudent(){
        return service.getAllStudents();
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){
        service.deleteStudent(id);
        return "student deleted with:" +id;
    }

}
