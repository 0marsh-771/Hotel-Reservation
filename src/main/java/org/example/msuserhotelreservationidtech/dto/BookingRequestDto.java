package org.example.msuserhotelreservationidtech.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.example.msuserhotelreservationidtech.status.BookingStatus;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookingRequestDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Long roomId;
    private Integer numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private BookingStatus status;
}
