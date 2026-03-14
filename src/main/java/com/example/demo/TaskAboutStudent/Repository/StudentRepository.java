package com.example.demo.TaskAboutStudent.Repository;

import com.example.demo.TaskAboutStudent.Entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
}
