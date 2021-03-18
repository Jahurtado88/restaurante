package com.adsi.restaurant.service.imp;

import com.adsi.restaurant.domain.Reservation;
import com.adsi.restaurant.domain.Restaurant;
import com.adsi.restaurant.domain.Turn;
import com.adsi.restaurant.repository.ReservationRepository;
import com.adsi.restaurant.repository.RestaurantRepository;
import com.adsi.restaurant.repository.TurnRepository;
import com.adsi.restaurant.service.ReservationService;
import com.adsi.restaurant.service.dto.ReservationDto;
import com.adsi.restaurant.service.exception.ObjectError;
import com.adsi.restaurant.service.exception.ObjectException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class ReservationServiceImp implements ReservationService {

    @Autowired
    RestaurantRepository restaurantRepository;

    @Autowired
    TurnRepository turnRepository;

    @Autowired
    ReservationRepository repository;

    public static final ModelMapper modelMapper = new ModelMapper();

    @Override
    public ReservationDto create(ReservationDto reservationDto) {
        Optional<Restaurant> restaurant = restaurantRepository.findById(reservationDto.getIdRestaurant());
        Reservation reservation = modelMapper.map(reservationDto, Reservation.class);
        if(!restaurant.isPresent()){
            throw new ObjectException("Error restaurante no existe",
                    new ObjectError(HttpStatus.BAD_REQUEST, "Error restaurante no existe"));
        }
        Optional<Turn> turn = turnRepository.findByName(reservationDto.getTurn());
        if(!turn.isPresent()){
            throw new ObjectException("El turno no existe",
                    new ObjectError(HttpStatus.BAD_REQUEST, "Error, el turno no existe"));
        }
        reservation.setDate(LocalDate.now());
        reservation.setLocator(restaurant.get().getName() + " - "+reservationDto.getTurn());
        reservation.setState(true);
        return modelMapper.map(repository.save(reservation), ReservationDto.class);
    }

    @Override
    public Page<ReservationDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(reservation -> modelMapper.map(reservation, ReservationDto.class));
    }
}
