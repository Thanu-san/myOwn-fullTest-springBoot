package kh.edu.istad.mytestrestapi.service.impl;

import kh.edu.istad.mytestrestapi.dto.CreateStudent;
import kh.edu.istad.mytestrestapi.model.Student;
import kh.edu.istad.mytestrestapi.repository.StudentRepository;
import kh.edu.istad.mytestrestapi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public List<Student> getAllStudent() {
        return studentRepository.selectAllStudent();
    }

    @Override
    public Student getStudentById(Integer id) {
        return studentRepository.selectStudentById(id)
                .orElseThrow();
    }

    @Override
    public Student createStudent(CreateStudent createStudent) {
//        Student student = new Student(
//                new Random().nextInt(20),
//                createStudent.name(),
//                createStudent.age(),
//                createStudent.grade(),
//                true
//        );
//        studentRepository.insert(student);
        return null;
    }

    @Override
    public Student deleteStudentById(Integer id) {
        Student student = getStudentById(id);
        studentRepository.deleteStudentById(student.getId());
        return student;
    }

    @Override
    public List<Student> findStudentByName(String name) {
        return studentRepository.findByName(name);
    }
}
