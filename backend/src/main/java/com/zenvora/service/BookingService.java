```java
package com.zenvora.service;

import com.zenvora.dto.BookingRequest;
import com.zenvora.model.Booking;
import com.zenvora.model.BookingStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookingService {

    private final Map<String, Booking> bookings =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    public Booking createBooking(BookingRequest request) {

        String reference = "ZV-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        Booking booking = new Booking(
                idGenerator.getAndIncrement(),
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
        return bookings.get(reference);
    }

    public boolean cancelBooking(String reference) {

        Booking booking = bookings.get(reference);

        if (booking == null) {
            return false;
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return true;
    }
}
```
