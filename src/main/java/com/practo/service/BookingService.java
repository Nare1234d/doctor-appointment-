package com.practo.service;

import com.practo.entity.User;
import com.practo.payload.BookingDto;

public interface BookingService {
    BookingDto createBooking(long doctorId, User user, BookingDto dto);
}
