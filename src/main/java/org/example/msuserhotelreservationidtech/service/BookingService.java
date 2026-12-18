package org.example.msuserhotelreservationidtech.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.msuserhotelreservationidtech.dto.BookingRequestDto;
import org.example.msuserhotelreservationidtech.dto.BookingResponseDto;
import org.example.msuserhotelreservationidtech.exception.*;
import org.example.msuserhotelreservationidtech.mapper.BookingMapper;
import org.example.msuserhotelreservationidtech.repository.BookingRepository;
import org.example.msuserhotelreservationidtech.repository.RoomRepository;
import org.example.msuserhotelreservationidtech.status.BookingStatus;
import org.example.msuserhotelreservationidtech.status.RoomStatus;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDate;
import java.util.List;

@Service
@Component
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final RoomRepository roomRepository;

    public BookingResponseDto getBookingById(Long theId){
        var tempBooking = bookingRepository.findById(theId)
                .orElseThrow(() -> new BookingNotFoundException("Could not find the Booking"));

        var mappedBooking = bookingMapper.toDto(tempBooking);

        return mappedBooking;
    }

    public List<BookingResponseDto> getAllBookings(){
        return bookingRepository.findAll().stream()
                 .map(booking -> bookingMapper.toDto(booking))
                 .toList();
    }

    @ResponseStatus(HttpStatus.CREATED)
    public void addBooking(BookingRequestDto dto){

       bookingRepository.save(bookingMapper.toEntity(dto));
    }

    public BookingResponseDto cancelBookingById(Long id){
        var tempBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Could not find the booking"));

        if(tempBooking.getStatus() == BookingStatus.CANCELLED){
            throw new CancelationNotAllowedException("Booking is already Canceled");
        }

        if(tempBooking.getStatus() == BookingStatus.CHECKED_OUT){
            throw new CancelationNotAllowedException("You are already checked-out your booking cannot be canceled");
        }

        tempBooking.setStatus(BookingStatus.CANCELLED);

        var savedBooking = bookingRepository.save(tempBooking);

        return bookingMapper.toDto(savedBooking);
    }

    @Transactional
    public void checkIn(Long id){
        var tempBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Could not find the booking"));

        var tempRoom = roomRepository.findById(tempBooking.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Could not find the room"));

        if(tempBooking.getStatus() != BookingStatus.BOOKED){
            throw new CheckInNotAllowedException("You have to book the room before checking in");
        }

        var today = LocalDate.now();
        var allowedCheckInDate = tempBooking.getCheckInDate();

        if(today.isBefore(allowedCheckInDate)){
            throw new CheckInNotAllowedException("You can only check in at least at the check in date");
        }

        if(tempRoom.getStatus() == RoomStatus.MAINTENANCE){
            throw new CheckInNotAllowedException("You cant check in while the room is under the maintenance");
        }

        tempBooking.setStatus(BookingStatus.CHECKED_IN);
        tempRoom.setStatus(RoomStatus.OCCUPIED);

        bookingRepository.save(tempBooking);
        roomRepository.save(tempRoom);
    }

    public void checkOut(Long id){
        var tempBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Could not find the booking"));

        var tempRoom = roomRepository.findById(tempBooking.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Could not find the room"));

        if(tempBooking.getStatus() != BookingStatus.CHECKED_IN){
            throw new CheckOutNotAllowedException("You have to be checked_in the room before checking out");
        }

        tempBooking.setStatus(BookingStatus.CHECKED_OUT);
        tempRoom.setStatus(RoomStatus.AVAILABLE);

        bookingRepository.save(tempBooking);
        roomRepository.save(tempRoom);
    }

    public void roomMaintenance(Long id){
        var tempRoom = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Could not find the room"));

        if(tempRoom.getStatus() == RoomStatus.OCCUPIED){
            throw new CantMaintainRoomException("Cant mark for maintenance while the room is occupied");
        }

        tempRoom.setStatus(RoomStatus.MAINTENANCE);

        roomRepository.save(tempRoom);
    }

    public void availRoom(Long id){
        var tempRoom = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException("Could not find the room"));

        if(tempRoom.getStatus() != RoomStatus.MAINTENANCE){
            throw new AvailRoomNotAllowedException("To avail the room it should be under maintenance");
        }

        tempRoom.setStatus(RoomStatus.AVAILABLE);

        roomRepository.save(tempRoom);
    }

    public List<BookingResponseDto> filterBookings(
            String email,
            String firstName,
            String lastName,
            Long roomId,
            BookingStatus status,
            LocalDate checkIn,
            LocalDate checkOut){

        return bookingRepository.findAll().stream()
                .filter(booking ->
                        email == null || booking.getEmail().equalsIgnoreCase(email))

                .filter(booking ->
                        firstName == null || booking.getFirstName().equalsIgnoreCase(firstName))

                .filter(booking ->
                        lastName == null || booking.getLastName().equalsIgnoreCase(lastName))

                .filter(booking ->
                        roomId == null || booking.getRoomId().equals(roomId))

                .filter(booking ->
                        status == null || booking.getStatus() == status)

                .filter(booking ->
                        checkIn == null || booking.getCheckInDate().equals(checkIn))

                .filter(booking ->
                        checkOut == null || booking.getCheckOutDate().equals(checkOut))

                .map(bookingMapper::toDto)

                .toList();
    }
}
