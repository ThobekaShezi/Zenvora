```java
package com.zenvora.controller;

import com.zenvora.dto.BookingRequest;
import com.zenvora.dto.RescheduleRequest;
import com.zenvora.model.Booking;
import com.zenvora.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(
            @Valid @RequestBody BookingRequest request) {

        return bookingService.createBooking(request);
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{reference}")
    public Booking getBooking(
            @PathVariable String reference) {

        return bookingService.getBookingByReference(reference);
    }

    @PutMapping("/{reference}/reschedule")
    public Booking rescheduleBooking(
            @PathVariable String reference,
            @Valid @RequestBody RescheduleRequest request) {

        return bookingService.rescheduleBooking(reference, request);
    }
}
```
