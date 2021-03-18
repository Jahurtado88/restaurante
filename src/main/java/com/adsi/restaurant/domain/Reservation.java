package com.adsi.restaurant.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "serial")
    private int id;

    private String locator;
    private Long latitude;
    private Long longitude;
    private int person;
    private LocalDate date;
    private String turn;
    private Boolean state;

    @ManyToOne
    private Restaurant restaurant;

}
