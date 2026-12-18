package org.example.msuserhotelreservationidtech.controller;

import lombok.RequiredArgsConstructor;
import org.example.msuserhotelreservationidtech.service.BookingService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final BookingService bookingService;

    @PatchMapping("/{id}/maintenance")
    public void roomMaintenance(@PathVariable Long id){
        bookingService.roomMaintenance(id);
    }

    @PatchMapping("/{id}/available")
    public void availRoom(@PathVariable Long id){
        bookingService.availRoom(id);
    }
}
