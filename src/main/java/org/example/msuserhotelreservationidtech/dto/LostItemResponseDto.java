package org.example.msuserhotelreservationidtech.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msuserhotelreservationidtech.status.LostAndFoundStatus;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LostItemResponseDto {
    private Long id;
    private Long roomId;
    private String itemName;
    private String itemDescription;
    private LocalDate foundDate;
    private String foundBy;
    private LostAndFoundStatus status;
}
