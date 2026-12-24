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

    private BookingRequest request() {
        BookingRequest r = new BookingRequest();
        r.setCustomerName("Test Customer");
        r.setEmail("test@example.com");
        r.setServiceCategory("Healthcare");
        r.setBusinessName("Test Clinic");
        r.setBookingDate(java.time.LocalDate.now().plusDays(1));
        r.setBookingTime(java.time.LocalTime.of(10, 30));
        return r;
    }

    @Test
    void shouldCreateBookingSuccessfully() {
        Booking booking = bookingService.createBooking(request());
        assertNotNull(booking);
        assertNotNull(booking.getReference());
        assertTrue(booking.getReference().startsWith("ZV-"));
        assertEquals("Test Customer", booking.getCustomerName());
    }

    @Test
    void shouldRetrieveExistingBooking() {
        Booking created = bookingService.createBooking(request());
        Booking found = bookingService.getBookingByReference(created.getReference());
        assertEquals(created.getReference(), found.getReference());
    }

    @Test
    void shouldThrowExceptionWhenBookingDoesNotExist() {
        assertThrows(BookingNotFoundException.class,
                () -> bookingService.getBookingByReference("ZV-UNKNOWN"));
    }
}
