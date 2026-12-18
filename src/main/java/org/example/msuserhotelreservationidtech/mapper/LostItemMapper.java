package org.example.msuserhotelreservationidtech.mapper;

import org.example.msuserhotelreservationidtech.dto.LostItemRequestDto;
import org.example.msuserhotelreservationidtech.dto.LostItemResponseDto;
import org.example.msuserhotelreservationidtech.entity.LostItemEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LostItemMapper {

    LostItemResponseDto toDto(LostItemEntity entity);

    LostItemEntity toEntity(LostItemRequestDto dto);

}
