package com.example.demo.TaskAboutStudent.Controller;

import com.example.demo.TaskAboutStudent.Entity.StudentEntity;
import com.example.demo.TaskAboutStudent.Service.StudentService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    public final StudentService studentService;

    @GetMapping("/{id}")
    public StudentEntity findById(@PathVariable Integer id){
        return studentService.findById(id);
    }

    @GetMapping
    public List<StudentEntity> getListOfStudent(){
        return studentService.getListOfStudent();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public void deleteStudentById(@PathVariable Integer id){
        studentService.deleteStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addNewStudent(@RequestBody StudentEntity student){
        studentService.addNewStudent(student);
    }

    @PutMapping("/{id}")
    public void updateStudentById(@PathVariable Integer id, @RequestBody StudentEntity student){
        studentService.updateStudentById(id, student);
    }
}
