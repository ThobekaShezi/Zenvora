package com.zenvora.service;

import com.zenvora.dto.BookingRequest;
import com.zenvora.exception.BookingNotFoundException;
import com.zenvora.model.Booking;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class BookingService {

    private final Map<String, Booking> bookings = new HashMap<>();

    public Booking createBooking(BookingRequest request) {
        Booking booking = new Booking();
        booking.setReference("ZV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        booking.setCustomerName(request.getCustomerName());
        booking.setEmail(request.getEmail());
        booking.setServiceCategory(request.getServiceCategory());
        booking.setBusinessName(request.getBusinessName());
        booking.setBookingDate(request.getBookingDate());
        booking.setBookingTime(request.getBookingTime());
        bookings.put(booking.getReference(), booking);
        return booking;
    }

    public Booking getBookingByReference(String reference) {
        Booking booking = bookings.get(reference);
        if (booking == null) {
            throw new BookingNotFoundException("Booking not found: " + reference);
        }
        return booking;
    }
}
