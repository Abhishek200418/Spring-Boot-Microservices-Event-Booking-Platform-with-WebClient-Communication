package com.example.EventService.Service;

import com.example.EventService.Model.Events;
import com.example.EventService.Repository.EventsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventsRepo repo;

    public Events create(Events events){
        return repo.save(events);
    }

    public List<Events> GetAllEvent(){
        return repo.findAll();
    }
    public Events Geteventbyid(int EventId){
        return repo.findById(EventId).orElse(null);
    }
    public void deletebyid(int id){
        repo.deleteById(id);
    }
    public Events updateevent(int id,Events upadateevents){
        Events events=repo.findById(id).orElse(null);
        if(events!=null){
            events.setEvent_name(upadateevents.getEvent_name());
            events.setLocation(upadateevents.getLocation());
            events.setPrice(upadateevents.getPrice());
            return repo.save(events);
        }
        return null;
    }
}
