package com.coffeeshop.service;

import com.coffeeshop.dto.BookingRequest;
import com.coffeeshop.entity.Booking;
import com.coffeeshop.entity.CoffeeTable;

import java.util.List;

public interface BookingService {
    Booking createBooking(BookingRequest request);
    Booking getBookingById(Long id);
    List<Booking> getBookingsByUser(Long userId);
    List<Booking> getAllBookings();
    Booking updateBookingStatus(Long id, Booking.BookingStatus status);
    List<CoffeeTable> getAvailableTables();
    List<CoffeeTable> getAvailableTablesForTime(java.time.LocalDateTime bookingTime);
}

