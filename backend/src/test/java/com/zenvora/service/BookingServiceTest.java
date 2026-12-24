```java
package com.zenvora.service;

import com.zenvora.dto.BookingRequest;
import com.zenvora.exception.BookingNotFoundException;
import com.zenvora.model.Booking;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {

    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        bookingService = new BookingService();
    }

    @Test
    void shouldCreateBookingSuccessfully() {

        BookingRequest request = new BookingRequest();
        request.setCustomerName("Test Customer");
        request.setEmail("test@example.com");
        request.setServiceCategory("Healthcare");
        request.setBusinessName("Test Clinic");
        request.setBookingDate(
                java.time.LocalDate.now().plusDays(1)
        );
        request.setBookingTime(
                java.time.LocalTime.of(10, 30)
        );

        Booking booking = bookingService.createBooking(request);

        assertNotNull(booking);
        assertNotNull(booking.getReference());
        assertTrue(booking.getReference().startsWith("ZV-"));
        assertEquals("Test Customer", booking.getCustomerName());
    }

    @Test
    void shouldRetrieveExistingBooking() {

        BookingRequest request = new BookingRequest();
        request.setCustomerName("Test Customer");
        request.setEmail("test@example.com");
        request.setServiceCategory("Healthcare");
        request.setBusinessName("Test Clinic");
        request.setBookingDate(
                java.time.LocalDate.now().plusDays(1)
        );
        request.setBookingTime(
                java.time.LocalTime.of(10, 30)
        );

        Booking created = bookingService.createBooking(request);

        Booking found = bookingService.getBookingByReference(
                created.getReference()
        );

        assertEquals(created.getReference(), found.getReference());
    }

    @Test
    void shouldThrowExceptionWhenBookingDoesNotExist() {

        assertThrows(
                BookingNotFoundException.class,
                () -> bookingService.getBookingByReference("ZV-UNKNOWN")
        );
    }
}
```
