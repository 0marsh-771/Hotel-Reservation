package org.example.msuserhotelreservationidtech.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msuserhotelreservationidtech.status.LostAndFoundStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LostItemUpdateDto {
    LostAndFoundStatus status;
}
