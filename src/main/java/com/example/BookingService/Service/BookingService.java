package com.example.BookingService.Service;

import com.example.BookingService.Dto.BookingResponeDto;
import com.example.BookingService.Dto.EventDto;
import com.example.BookingService.Dto.UserDto;
import com.example.BookingService.Model.Bookings;
import com.example.BookingService.Repository.BookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepo repo;

    @Autowired
    private WebClient webClient;

        public Bookings CreateBookings(Bookings bookings){
            return repo.save(bookings);
        }


        public List<Bookings> getAllBookings(){
            return repo.findAll();
        }

    public BookingResponeDto getFullBookingDetails(int bookingid){

        Bookings booking = repo.findById(bookingid).orElse(null);

        if(booking == null){
            return null;
        }

        UserDto user = webClient.get()
                .uri("http://localhost:8081/User/" + booking.getUserID())
                .retrieve()
                .bodyToMono(UserDto.class)
                .block();

        EventDto event = webClient.get()
                .uri("http://localhost:8084/events/" + booking.getEventID())
                .retrieve()
                .bodyToMono(EventDto.class)
                .block();

        BookingResponeDto response = new BookingResponeDto();

        response.setBookingId(booking.getId());
        response.setTickets(booking.getTickets());
        response.setUser(user);
        response.setEvent(event);

        return response;
    }


       public UserDto getUserDetails(int UserID){
            return webClient.get()
                    .uri("http://localhost:8081/User/"+UserID)
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .block();
       }

       public EventDto getEventDetails(int EventId){
           return webClient.get()
                   .uri("http://localhost:8084/events/"+EventId)
                   .retrieve()
                   .bodyToMono(EventDto.class)
                   .block();
       }


}
