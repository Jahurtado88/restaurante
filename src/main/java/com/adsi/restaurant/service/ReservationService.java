package com.adsi.restaurant.service;

import com.adsi.restaurant.service.dto.ReservationDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReservationService {

    ReservationDto create(ReservationDto reservationDto);
    Page<ReservationDto> findAll(Pageable pageable);
}
