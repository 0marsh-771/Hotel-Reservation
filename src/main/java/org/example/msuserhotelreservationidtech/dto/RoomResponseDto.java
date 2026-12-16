package org.example.msuserhotelreservationidtech.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msuserhotelreservationidtech.status.RoomStatus;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RoomResponseDto {
    private Long id;
    private Integer numberOfGuests;
    private BigDecimal price;
    private RoomStatus status;
}
