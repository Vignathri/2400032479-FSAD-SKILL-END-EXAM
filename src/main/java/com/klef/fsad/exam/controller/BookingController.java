package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;

@RestController
public class BookingController 
{
    @Autowired
    private BookingService bookingService;

    @PostMapping("/addbooking")
    public String addBooking(@RequestBody Booking booking)
    {
        return bookingService.addBooking(booking);
    }

    @DeleteMapping("/deletebooking/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        return bookingService.deleteBooking(id);
    }
}
