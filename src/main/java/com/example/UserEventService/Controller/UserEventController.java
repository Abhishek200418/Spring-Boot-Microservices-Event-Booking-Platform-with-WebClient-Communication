package com.example.UserEventService.Controller;

import com.example.UserEventService.Model.UserEvent;
import com.example.UserEventService.Service.UserEventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserEventController {
    @Autowired
    public UserEventService Service;
    @PostMapping("Login")
    public String Login(@RequestBody UserEvent user){
        return Service.Login(user);
    }
    @PostMapping("Register")
    public UserEvent Register(@RequestBody UserEvent user){
        return Service.Register(user);
    }
    @GetMapping("User")
    public List<UserEvent> getAllUser(){
        return Service.getAllUsers();
    }
    @GetMapping("User/{userId}")
    public UserEvent getUsersbyid(@PathVariable int userId){
        return Service.getUserById(userId);
    }

    @DeleteMapping("User/{id}")
    public void Deletebyid(@PathVariable int id){
        Service.DeleteUserByid(id);
    }
}
