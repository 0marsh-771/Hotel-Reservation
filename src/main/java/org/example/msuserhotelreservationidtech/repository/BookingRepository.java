package org.example.msuserhotelreservationidtech.repository;

import org.example.msuserhotelreservationidtech.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
}
