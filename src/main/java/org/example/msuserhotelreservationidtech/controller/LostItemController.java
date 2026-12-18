package org.example.msuserhotelreservationidtech.controller;

import lombok.RequiredArgsConstructor;
import org.example.msuserhotelreservationidtech.dto.LostItemRequestDto;
import org.example.msuserhotelreservationidtech.dto.LostItemResponseDto;
import org.example.msuserhotelreservationidtech.dto.LostItemUpdateDto;
import org.example.msuserhotelreservationidtech.service.LostItemService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lost-and-found")
@RequiredArgsConstructor
public class LostItemController {
    private final LostItemService lostItemService;

    @GetMapping
    public List<LostItemResponseDto> getAllItems(){
        return lostItemService.getAllItems();
    }

    @GetMapping("/{id}")
    public LostItemResponseDto getItemById(@PathVariable Long id){
        return lostItemService.getItemById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void addItem(@RequestBody LostItemRequestDto dto){
        lostItemService.addItem(dto);
    }

    @PatchMapping("/{id}/status")
    public void updateItem(@PathVariable Long id,
                           @RequestBody LostItemUpdateDto dto){

        lostItemService.updateStatus(id, dto.getStatus());

    }
}
