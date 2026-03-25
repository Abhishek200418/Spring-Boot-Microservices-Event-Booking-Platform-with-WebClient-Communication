package com.example.BookingService.Repository;

import com.example.BookingService.Model.Bookings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepo extends JpaRepository<Bookings,Integer> {

}
