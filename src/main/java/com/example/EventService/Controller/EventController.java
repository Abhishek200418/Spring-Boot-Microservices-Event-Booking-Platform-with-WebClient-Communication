package com.example.EventService.Controller;

import com.example.EventService.Model.Events;
import com.example.EventService.Service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EventController {
    @Autowired
    private EventService Service;

    @PostMapping("events")
    public Events addEvents(@RequestBody Events events){
        return Service.create(events);
    }
    @GetMapping("events")
    public List<Events> geAllEvents(){
        return Service.GetAllEvent();
    }
    @GetMapping("events/{eventId}")
    public Events getEventByID(@PathVariable int eventId){
        return Service.Geteventbyid(eventId);
    }
    @DeleteMapping("events/{id}")
    public void DeleteById(@PathVariable int id){
        Service.deletebyid(id);
    }
    @PutMapping("events/{id}")
    public Events updateevent(@PathVariable int id,@RequestBody Events events){
        return Service.updateevent(id,events);
    }

}
