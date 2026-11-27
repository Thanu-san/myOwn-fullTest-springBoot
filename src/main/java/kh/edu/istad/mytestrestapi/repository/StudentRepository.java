package kh.edu.istad.mytestrestapi.repository;


import kh.edu.istad.mytestrestapi.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Repository
public class StudentRepository {

    public List<Student> students;

    public StudentRepository() {
        students = new ArrayList<>();

//        Student student1 = new Student(1,"San Sengthanu",20,'C', true);
//        Student student2 = new Student(2,"Neag Thana",20,'C', true);
//        Student student3 = new Student(3,"San Sengthanu",20,'C', true);
//
//        students.add(student1);
//        students.add(student2);
//        students.add(student3);
    }

    public List<Student> selectAllStudent() {
        return students;
    }

    public Optional<Student> selectStudentById(Integer id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public void insert(Student student) {
        students.add(student);
    }

    public void deleteStudentById(Integer id) {
        students.removeIf(student -> student.getId().equals(id));
    }

    public List<Student> findByName(String name) {
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}
