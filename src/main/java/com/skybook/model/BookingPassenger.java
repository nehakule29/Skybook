package com.skybook.model;
import java.io.Serializable;
public record BookingPassenger(String passengerName, String passportNumber, String seatNumber) implements Serializable {}
