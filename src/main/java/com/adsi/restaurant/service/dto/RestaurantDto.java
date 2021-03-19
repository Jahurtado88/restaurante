package com.adsi.restaurant.service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
public class RestaurantDto implements Serializable {
    @Id
    private int id;

    @NotEmpty(message = "Este campo no puede estar vacio")
    @Size(min = 3, message = "El tamaño del campo debe ser mínimo 3 caracteres")
    private String name;
    private String description;
    @NotEmpty(message = "Este campo no puede estar vacio")
    @Size(min = 3, message = "El tamaño del campo debe ser mínimo 3 caracteres")
    private String address;
    private String typeImage;
    @Lob
    private byte[] image;
}
