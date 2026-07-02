package com.coffeeshop.service.impl;

import com.coffeeshop.dto.BookingRequest;
import com.coffeeshop.entity.*;
import com.coffeeshop.repository.*;
import com.coffeeshop.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final TableRepository tableRepository;

    @Override
    @Transactional
    public Booking createBooking(BookingRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        CoffeeTable table = tableRepository.findById(request.getTableId())
                .orElseThrow(() -> new RuntimeException("Table not found"));

        // Check if table is available
        if (table.getStatus() != CoffeeTable.TableStatus.AVAILABLE) {
            throw new RuntimeException("Table is not available");
        }

        // Check for conflicting bookings
        LocalDateTime bookingEnd = request.getBookingTime().plusMinutes(
                request.getDuration() != null ? request.getDuration() : 120
        );

        List<Booking> conflictingBookings = bookingRepository.findBookingsBetweenTimes(
                request.getBookingTime(), bookingEnd
        );

        if (!conflictingBookings.isEmpty()) {
            throw new RuntimeException("Table is already booked for this time slot");
        }

        Booking booking = Booking.builder()
                .user(user)
                .coffeeTable(table)
                .bookingTime(request.getBookingTime())
                .duration(request.getDuration() != null ? request.getDuration() : 120)
                .numberOfGuests(request.getNumberOfGuests())
                .specialRequests(request.getSpecialRequests())
                .status(Booking.BookingStatus.PENDING)
                .build();

        // Update table status
        table.setStatus(CoffeeTable.TableStatus.RESERVED);
        tableRepository.save(table);

        return bookingRepository.save(booking);
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    @Override
    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserUserId(userId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    @Transactional
    public Booking updateBookingStatus(Long id, Booking.BookingStatus status) {
        Booking booking = getBookingById(id);
        booking.setStatus(status);

        // Update table status based on booking status
        CoffeeTable table = booking.getCoffeeTable();
        if (status == Booking.BookingStatus.COMPLETED || status == Booking.BookingStatus.CANCELLED) {
            table.setStatus(CoffeeTable.TableStatus.AVAILABLE);
            tableRepository.save(table);
        }

        return bookingRepository.save(booking);
    }

    @Override
    public List<CoffeeTable> getAvailableTables() {
        return tableRepository.findByStatus(CoffeeTable.TableStatus.AVAILABLE);
    }

    @Override
    public List<CoffeeTable> getAvailableTablesForTime(LocalDateTime bookingTime) {
        return tableRepository.findAvailableTablesWithCapacity(1);
    }
}

