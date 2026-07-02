package com.coffeeshop.repository;

import com.coffeeshop.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserUserId(Long userId);
    List<Booking> findByCoffeeTableTableId(Long tableId);
    List<Booking> findByStatus(Booking.BookingStatus status);
    
    @Query("SELECT b FROM Booking b WHERE b.bookingTime BETWEEN :startTime AND :endTime AND b.status IN ('PENDING', 'CONFIRMED')")
    List<Booking> findBookingsBetweenTimes(LocalDateTime startTime, LocalDateTime endTime);
    
    @Query("SELECT b FROM Booking b WHERE b.status IN ('PENDING', 'CONFIRMED') ORDER BY b.bookingTime ASC")
    List<Booking> findUpcomingBookings();
}

