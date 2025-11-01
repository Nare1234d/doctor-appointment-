package com.practo.controller;


import com.practo.entity.User;
import com.practo.payload.BookingDto;
import com.practo.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {

    private BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<BookingDto> createBooking(
            @RequestParam long doctorId,
            @AuthenticationPrincipal User user,
            @RequestBody BookingDto dto
            ){
        BookingDto bookingCreated = bookingService.createBooking(doctorId, user, dto);
        return new ResponseEntity<>(bookingCreated, HttpStatus.CREATED);
    }
}
