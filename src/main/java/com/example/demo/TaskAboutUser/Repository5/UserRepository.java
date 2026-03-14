package com.example.demo.TaskAboutUser.Repository5;

import com.example.demo.TaskAboutUser.Entity5.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer> {
    UserEntity findByName(String name);
}
