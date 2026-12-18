package org.example.msuserhotelreservationidtech.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.msuserhotelreservationidtech.status.LostAndFoundStatus;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "lost_and_found")
public class LostItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long roomId;
    private String itemName;
    private String itemDescription;
    private LocalDate foundDate;
    private String foundBy;
    @Enumerated(EnumType.STRING)
    private LostAndFoundStatus status;
}
