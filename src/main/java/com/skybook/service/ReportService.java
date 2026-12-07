package com.skybook.service;
import com.skybook.enums.BookingStatus;
import com.skybook.model.Booking;
import com.skybook.repository.BookingRepository;
import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;
public class ReportService {
    private final BookingRepository bookings;
    public ReportService(BookingRepository bookings) { this.bookings=bookings; }
    public long confirmedBookingCount() {
        return bookings.findAll().stream().filter(b -> b.getStatus()==BookingStatus.CONFIRMED).count();
    }
    public BigDecimal confirmedBookingValue() {
        return bookings.findAll().stream().filter(b -> b.getStatus()==BookingStatus.CONFIRMED)
                .map(Booking::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public Map<BookingStatus, Long> bookingsByStatus() {
        return bookings.findAll().stream().collect(Collectors.groupingBy(Booking::getStatus, Collectors.counting()));
    }
}
