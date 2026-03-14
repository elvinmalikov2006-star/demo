package com.example.demo.TaskAboutUser.Service5;

import com.example.demo.TaskAboutUser.Entity5.UserEntity;
import com.example.demo.TaskAboutUser.Repository5.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    public final UserRepository userRepository;

    public UserEntity getUserById(Integer id){
        return userRepository.findById(id).get();
    }

    public UserEntity getUserByName(String name){
        return userRepository.findByName(name);
    }

    public void deleteUserById(Integer id){
        userRepository.deleteById(id);
    }

    public void addUser(UserEntity userEntity){
        userRepository.save(userEntity);
    }

    public void updateUserById(Integer id, UserEntity newEntity){
        var entity = userRepository.findById(id).get();
        entity.setName(newEntity.getName());
        entity.setAge(newEntity.getAge());
        entity.setSalary(newEntity.getSalary());
        userRepository.save(entity);
    }
}
