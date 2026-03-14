package com.example.demo.TaskAboutUser.Controller5;

import com.example.demo.TaskAboutUser.Entity5.UserEntity;
import com.example.demo.TaskAboutUser.Service5.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    public final UserService userService;

    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Integer id){
        return userService.getUserById(id);
    }

    @GetMapping("/name")
    public UserEntity getUserByName(@RequestParam(required = false) String name){
        return userService.getUserByName(name);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable Integer id){
        userService.deleteUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addUser(@RequestBody UserEntity userEntity){
        userService.addUser(userEntity);
    }

    @PutMapping("/{id}")
    public void updateUserById(@PathVariable Integer id, @RequestBody UserEntity userEntity){
        userService.updateUserById(id, userEntity);
    }
}
