package kh.edu.istad.mytestrestapi.service;

import kh.edu.istad.mytestrestapi.dto.CreateStudent;
import kh.edu.istad.mytestrestapi.model.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudent();

    Student getStudentById(Integer id);

    Student createStudent(CreateStudent createStudent);

    Student deleteStudentById(Integer id);

    List<Student> findStudentByName(String name);
}
