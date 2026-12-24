package com.zenvora.controller;

import com.zenvora.dto.BookingRequest;
import com.zenvora.model.Booking;
import com.zenvora.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking createBooking(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }

    @GetMapping("/{reference}")
    public Booking getBooking(@PathVariable String reference) {
        return bookingService.getBookingByReference(reference);
    }
}
