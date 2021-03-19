package com.adsi.restaurant.web.rest;

import com.adsi.restaurant.service.ReservationService;
import com.adsi.restaurant.service.dto.ReservationDto;
import com.adsi.restaurant.service.dto.TurnDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservation")
public class ReservationResource {

    @Autowired
    ReservationService service;

    @PostMapping("/")
    public ResponseEntity<ReservationDto> create(@RequestBody ReservationDto reservationDto){
        return new ResponseEntity<>(service.create(reservationDto), HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<Page<ReservationDto>> findAll(@PageableDefault(page=0, size = 10) Pageable pageable){
        return new ResponseEntity<>(service.findAll(pageable), HttpStatus.OK);
    }

}
