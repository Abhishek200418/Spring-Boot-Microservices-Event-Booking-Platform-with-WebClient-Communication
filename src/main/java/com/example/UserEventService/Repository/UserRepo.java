package com.example.UserEventService.Repository;

import com.example.UserEventService.Model.UserEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEvent,Integer> {


    UserEvent findByusername(String username);


}
