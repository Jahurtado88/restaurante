package com.adsi.restaurant.service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@NoArgsConstructor
public class TurnReportDTO {
    private int id;
    private String name;
    private String nameRestaurant;
}
