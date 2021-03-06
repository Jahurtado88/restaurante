package com.adsi.restaurant.service;

import com.adsi.restaurant.service.dto.RestaurantDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface RestaurantService {

    List<RestaurantDto> findAll();

    RestaurantDto findById(Integer id);

    RestaurantDto create(RestaurantDto restaurantDto);

    RestaurantDto update(RestaurantDto restaurantDto);

    RestaurantDto updateImage(MultipartFile image, Integer id) throws IOException;
}
