package com.skybook.model;
import com.skybook.enums.SeatClass;
import com.skybook.enums.SeatStatus;
import java.io.Serializable;

public class Seat implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String number;
    private final SeatClass seatClass;
    private SeatStatus status = SeatStatus.AVAILABLE;
    public Seat(String number, SeatClass seatClass) { this.number = number; this.seatClass = seatClass; }
    public String getNumber() { return number; }
    public SeatClass getSeatClass() { return seatClass; }
    public synchronized SeatStatus getStatus() { return status; }
    public synchronized boolean reserve() {
        if (status != SeatStatus.AVAILABLE) return false;
        status = SeatStatus.BOOKED;
        return true;
    }
    public synchronized void release() {
        if (status == SeatStatus.BOOKED || status == SeatStatus.HELD) status = SeatStatus.AVAILABLE;
    }
}
