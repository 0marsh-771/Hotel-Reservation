package org.example.msuserhotelreservationidtech.controller;

import lombok.RequiredArgsConstructor;
import org.example.msuserhotelreservationidtech.dto.BookingRequestDto;
import org.example.msuserhotelreservationidtech.dto.BookingResponseDto;
import org.example.msuserhotelreservationidtech.service.BookingService;
import org.example.msuserhotelreservationidtech.status.BookingStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @GetMapping("/{id}")
    public BookingResponseDto getBookingById(@PathVariable Long id){

       return bookingService.getBookingById(id);
    }

    @GetMapping
    public List<BookingResponseDto> getAllBookings(){
        return bookingService.getAllBookings();
    }

    @PostMapping
    public void addBooking(@RequestBody BookingRequestDto dto){
        bookingService.addBooking(dto);
    }

    @PostMapping("/{id}/cancel")
    public BookingResponseDto cancelBooking(@PathVariable Long id){
        return bookingService.cancelBookingById(id);
    }

    @PatchMapping("/{id}/checkIn")
    public void checkIn(@PathVariable Long id){
        bookingService.checkIn(id);
    }

    @PatchMapping("/{id}/checkOut")
    public void checkOut(@PathVariable Long id){
        bookingService.checkOut(id);
    }

    @GetMapping("/filter")
    public List<BookingResponseDto> filterBookings(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) Long roomId,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) LocalDate checkIn,
            @RequestParam(required = false)  LocalDate checkOut
            ){

        return bookingService.filterBookings(
                email,
                firstName,
                lastName,
                roomId,
                status,
                checkIn,
                checkOut
        );
    }
}
