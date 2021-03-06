package com.adsi.restaurant.service.imp;

import com.adsi.restaurant.domain.Restaurant;
import com.adsi.restaurant.repository.RestaurantRepository;
import com.adsi.restaurant.service.RestaurantService;
import com.adsi.restaurant.service.dto.RestaurantDto;
import com.adsi.restaurant.service.exception.ObjectError;
import com.adsi.restaurant.service.exception.ObjectException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RestaurantServiceImp implements RestaurantService {

    @Autowired
    RestaurantRepository repository;

    public static final ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<RestaurantDto> findAll() {
        return repository.findAll()
                .stream()
                .map(restaurant -> modelMapper.map(restaurant, RestaurantDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RestaurantDto findById(Integer id) {
        Optional<Restaurant> optional = repository.findById(id);
        if (optional.isPresent()) {
            return modelMapper.map(optional.get(), RestaurantDto.class);
        }
        return null;
    }

    @Override
    public RestaurantDto create(RestaurantDto restaurantDto) {
        if (restaurantDto.getId() != 0) {
            Optional<Restaurant> restaurant = repository.findById(restaurantDto.getId());
            if (restaurant.isPresent()) {
                throw new ObjectException("Error restaurante ya existe",
                        new ObjectError(HttpStatus.BAD_REQUEST, "Error restaurante ya existe"));
            }
        }
        return modelMapper.map(repository.save(modelMapper.map(restaurantDto, Restaurant.class)), RestaurantDto.class);
    }

    @Override
    public RestaurantDto update(RestaurantDto restaurantDto) {
        Optional<Restaurant> restaurant = repository.findById(restaurantDto.getId());
        if (!restaurant.isPresent()) {
            throw new ObjectException("Error restaurante no existe",
                    new ObjectError(HttpStatus.BAD_REQUEST, "Error restaurante no existe"));
        }
        return modelMapper.map(repository.save(modelMapper.map(restaurantDto, Restaurant.class)), RestaurantDto.class);
    }

    @Override
    public RestaurantDto updateImage(MultipartFile image, Integer id) throws IOException {
        Optional<Restaurant> optionalRestaurant = repository.findById(id);
        if (!optionalRestaurant.isPresent()) {
            throw new ObjectException("El restaurante no existe para actualizar la imagen",
                    new ObjectError(HttpStatus.BAD_REQUEST, "El restaurante no existe para actualizar la imagen"));
        }
        if (image.isEmpty()) {
            throw new ObjectException("La imagen no esta presente",
                    new ObjectError(HttpStatus.BAD_REQUEST, "La imagen no puede estar vacia"));
        }
        if (!Objects.equals(image.getContentType(), "image/png")) {
            throw new ObjectException("La extensión de la imagen no es permitida",
                    new ObjectError(HttpStatus.BAD_REQUEST, "La extensión de la imagen no es permitida"));
        }
        optionalRestaurant.get().setImage(image.getBytes());
        optionalRestaurant.get().setTypeImage(image.getContentType());
        return modelMapper.map(repository.save(optionalRestaurant.get()), RestaurantDto.class);
    }
}
