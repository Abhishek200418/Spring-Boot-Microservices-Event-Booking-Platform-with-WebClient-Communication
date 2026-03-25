package com.example.UserEventService.Service;

import com.example.UserEventService.Model.UserEvent;
import com.example.UserEventService.Repository.UserRepo;
import com.example.UserEventService.Security.Jwtuntil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserEventService {
    @Autowired
    private UserRepo repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private Jwtuntil jwtuntil;

    public String Login(UserEvent userevent){
        UserEvent dbuser=repo.findByusername(userevent.getUsername());
        if (dbuser != null && passwordEncoder.matches(userevent.getPassword(), dbuser.getPassword())) {
            return jwtuntil.generateToken(userevent.getUsername());

        }
        return "invaild creditional";
    }

    public UserEvent Register(UserEvent user){
        String password=passwordEncoder.encode(user.getPassword());
        user.setPassword(password);
        return repo.save(user);
    }

    public List<UserEvent> getAllUsers(){
        return repo.findAll();
    }

    public UserEvent getUserById(int UserID){
        return repo.findById(UserID).orElse(null);
    }

    public void DeleteUserByid(int id){
        repo.deleteById(id);
    }

}
