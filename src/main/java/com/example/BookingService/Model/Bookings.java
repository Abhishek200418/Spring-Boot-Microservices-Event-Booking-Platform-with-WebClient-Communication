package com.example.BookingService.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Bookings {
    @Id
    private int id;
    private int userID;
    private int eventID;
    private int Tickets;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getEventID() {
        return eventID;
    }

    public void setEventID(int eventID) {
        this.eventID = eventID;
    }

    public int getTickets() {
        return Tickets;
    }

    public void setTickets(int tickets) {
        Tickets = tickets;
    }
}
