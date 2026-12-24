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
