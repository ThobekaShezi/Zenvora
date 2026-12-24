package com.zenvora.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private String reference;
    private String customerName;
    private String email;
    private String serviceCategory;
    private String businessName;
    private LocalDate bookingDate;
    private LocalTime bookingTime;

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getServiceCategory() { return serviceCategory; }
    public void setServiceCategory(String serviceCategory) { this.serviceCategory = serviceCategory; }
    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
    public LocalTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalTime bookingTime) { this.bookingTime = bookingTime; }
}
