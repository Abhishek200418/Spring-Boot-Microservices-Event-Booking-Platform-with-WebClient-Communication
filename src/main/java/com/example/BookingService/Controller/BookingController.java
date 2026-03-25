package com.example.BookingService.Controller;

import com.example.BookingService.Dto.BookingResponeDto;
import com.example.BookingService.Dto.EventDto;
import com.example.BookingService.Dto.UserDto;
import com.example.BookingService.Model.Bookings;
import com.example.BookingService.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookingController {
    @Autowired
    private BookingService Service;

    @PostMapping("bookings")
    public Bookings createBookings(@RequestBody Bookings bookings) {
        return Service.CreateBookings(bookings);
    }

    @GetMapping("bookings")
    public List<Bookings> getAllBookings() {
        return Service.getAllBookings();
    }

    @GetMapping("bookings/{bookingId}")
    public BookingResponeDto getBookingById(@PathVariable int bookingId) {
        return Service.getFullBookingDetails(bookingId);
    }

    @GetMapping("bookings/User/{UserID}")
    public UserDto getUserDetails(@PathVariable int UserID) {
        return Service.getUserDetails(UserID);
    }

    @GetMapping("bookings/events/{EventId}")
    public EventDto getEventdetails(@PathVariable int EventId) {
        return Service.getEventDetails(EventId);
    }


}
