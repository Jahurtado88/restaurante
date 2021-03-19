package com.adsi.restaurant.service.dto;

import com.adsi.restaurant.domain.Restaurant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
public class ReservationDto implements Serializable {

    @Id
    private int id;

    private String locator;
    private Long latitude;
    private Long longitude;
    private int person;
    private LocalDate date;
    private String turn;
    private Boolean state;
    private int idRestaurant;
}
