package kh.edu.istad.mytestrestapi.controller;


import kh.edu.istad.mytestrestapi.dto.CreateStudent;
import kh.edu.istad.mytestrestapi.model.Student;
import kh.edu.istad.mytestrestapi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<Student> getAllStudent() {
        return studentService.getAllStudent();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/search")
    public List<Student> searchStudentName(@RequestParam String name) {
        return studentService.findStudentByName(name);
    }

    @PostMapping
    public Student createStudent(@RequestBody CreateStudent createStudent){
        return studentService.createStudent(createStudent);
    }

    @DeleteMapping("/{id}")
    public Student deleteStudent(@PathVariable Integer id) {
        return studentService.deleteStudentById(id);
    }
}
