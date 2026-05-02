package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;

@Service
public class BookingService 
{
    @Autowired
    private BookingRepository bookingRepository;

    public String addBooking(Booking booking)
    {
        bookingRepository.save(booking);
        return "Booking Added Successfully";
    }

    public String deleteBooking(int id)
    {
        Optional<Booking> obj = bookingRepository.findById(id);

        if(obj.isPresent())
        {
            bookingRepository.deleteById(id);
            return "Booking Deleted Successfully";
        }
        else
        {
            return "Booking ID Not Found";
        }
    }
}
