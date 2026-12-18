package org.example.msuserhotelreservationidtech.service;

import lombok.RequiredArgsConstructor;
import org.example.msuserhotelreservationidtech.dto.LostItemRequestDto;
import org.example.msuserhotelreservationidtech.dto.LostItemResponseDto;
import org.example.msuserhotelreservationidtech.exception.ItemNotFoundException;
import org.example.msuserhotelreservationidtech.exception.SameStatusException;
import org.example.msuserhotelreservationidtech.mapper.LostItemMapper;
import org.example.msuserhotelreservationidtech.repository.LostItemRepository;
import org.example.msuserhotelreservationidtech.status.LostAndFoundStatus;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
@RequiredArgsConstructor
public class LostItemService {
    private final LostItemRepository lostItemRepository;
    private final LostItemMapper lostItemMapper;

    public LostItemResponseDto getItemById(Long id){
        var tempItem = lostItemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Could not find the item with the id of: " + id));

        return lostItemMapper.toDto(tempItem);
    }

    public List<LostItemResponseDto> getAllItems(){
        return lostItemRepository.findAll().stream()
                .map(item -> lostItemMapper.toDto(item))
                .toList();
    }

    public void addItem(LostItemRequestDto dto){

        lostItemRepository.save(lostItemMapper.toEntity(dto));
    }

    public void updateStatus(Long id, LostAndFoundStatus newStatus){

        var tempItem = lostItemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Could not find the item with the id of: " + id));

        if(tempItem.getStatus() ==  newStatus){
            throw new SameStatusException("Status cannot be the same");
        }

        tempItem.setStatus(newStatus);

        lostItemRepository.save(tempItem);

    }

}
