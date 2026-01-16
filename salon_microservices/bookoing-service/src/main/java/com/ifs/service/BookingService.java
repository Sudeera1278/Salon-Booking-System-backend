package com.ifs.service;

import com.ifs.domain.BookingStatus;
import com.ifs.dto.BookingRequest;
import com.ifs.dto.SalonDTO;
import com.ifs.dto.ServiceDTO;
import com.ifs.dto.UserDTO;
import com.ifs.model.Booking;
import com.ifs.model.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking  createBooking(BookingRequest booking,
                          UserDTO user,
                          SalonDTO salon,
                          Set<ServiceDTO> serviceDTOSet) throws Exception;

    List<Booking> getBookingsByCustomer(Long customerId);
    List<Booking>getBookingsBySalon(Long salonId);
    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;
    List<Booking>getBookingsByDate(LocalDate date, Long salonId);
    SalonReport getSalonReport(Long salonId);




}
