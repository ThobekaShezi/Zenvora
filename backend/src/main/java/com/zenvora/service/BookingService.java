```java
package com.zenvora.service;

import com.zenvora.dto.BookingRequest;
import com.zenvora.exception.BookingNotFoundException;
import com.zenvora.model.Booking;
import com.zenvora.model.BookingStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BookingService {

    private final ConcurrentHashMap<String, Booking> bookings =
            new ConcurrentHashMap<>();

    public Booking createBooking(BookingRequest request) {

        String reference = generateReference();

        Booking booking = new Booking(
                null,
                reference,
                request.getCustomerName(),
                request.getEmail(),
                request.getServiceCategory(),
                request.getBusinessName(),
                request.getBookingDate(),
                request.getBookingTime(),
                BookingStatus.CONFIRMED,
                LocalDateTime.now()
        );

        bookings.put(reference, booking);

        return booking;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }

    public Booking getBookingByReference(String reference) {

        Booking booking = bookings.get(reference);

        if (booking == null) {
            throw new BookingNotFoundException(reference);
        }

        return booking;
    }

    private String generateReference() {
        return "ZV-" + UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();
    }
}
```
