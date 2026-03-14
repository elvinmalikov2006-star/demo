package com.example.demo.TaskAboutStudent.Service;

import com.example.demo.TaskAboutStudent.Entity.StudentEntity;
import com.example.demo.TaskAboutStudent.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    public final StudentRepository studentRepository;

    public StudentEntity findById(Integer id){
        return studentRepository.findById(id).get();
    }

    public List<StudentEntity> getListOfStudent(){
        return studentRepository.findAll();
    }

    public void deleteStudentById(Integer id){
        studentRepository.deleteById(id);
    }

    public void addNewStudent(StudentEntity student){
        studentRepository.save(student);
    }

    public void updateStudentById(Integer id, StudentEntity student){
        var newStudent = studentRepository.findById(id).get();
        newStudent.setName(student.getName());
        newStudent.setAge(student.getAge());
        newStudent.setSalary(student.getSalary());
        studentRepository.save(newStudent);
    }
}
