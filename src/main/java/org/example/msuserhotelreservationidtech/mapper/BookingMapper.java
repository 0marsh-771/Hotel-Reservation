package org.example.msuserhotelreservationidtech.mapper;

import org.example.msuserhotelreservationidtech.dto.BookingRequestDto;
import org.example.msuserhotelreservationidtech.dto.BookingResponseDto;
import org.example.msuserhotelreservationidtech.entity.BookingEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    BookingResponseDto toDto(BookingEntity entity);

    BookingEntity toEntity(BookingRequestDto dto);
}
