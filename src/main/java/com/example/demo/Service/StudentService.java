package com.example.demo.Service;

import com.example.demo.Entity.Student;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class StudentService {
    public ArrayList<Student> studentArrayList = new ArrayList<>();

    public ArrayList<Student> getStudentArrayList(){
        return studentArrayList;
    }

    public Student getStudentById(Integer id){
        return studentArrayList.get(id);
    }

    public void addStudent(Student student){
        studentArrayList.add(student);
    }

    public void deleteStudentById(Integer id){
        studentArrayList.remove(id.intValue());
    }

    public void updateStudent(Integer id, Student newStudent){
        var student = studentArrayList.get(id);
        student.setId(newStudent.getId());
        student.setName(newStudent.getName());
        student.setAge(newStudent.getAge());
        student.setEmail(newStudent.getEmail());
    }
}
