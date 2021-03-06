package com.adsi.restaurant.web.rest;

import com.adsi.restaurant.service.RestaurantService;
import com.adsi.restaurant.service.dto.RestaurantDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurant")
public class RestaurantResource {

    @Autowired
    RestaurantService service;

    @GetMapping("/")
    public ResponseEntity<List<RestaurantDto>> findAll() {
        return new ResponseEntity<>(service.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> findById(@PathVariable Integer id) {
        return new ResponseEntity<>(service.findById(id), HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<?> create(@Valid @RequestBody RestaurantDto restaurantDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return new ResponseEntity<>(organizeError(bindingResult),HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(service.create(restaurantDto), HttpStatus.OK);
    }

    @PutMapping("/")
    public ResponseEntity<?> update(@Valid @RequestBody RestaurantDto restaurantDto, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return new ResponseEntity<>(organizeError(bindingResult),HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(service.update(restaurantDto), HttpStatus.OK);
    }

    private Map<String, Object> organizeError(BindingResult bindingResult){
        Map<String, Object> response = new HashMap<>();
        List<String> errors = bindingResult.getFieldErrors()
                .stream()
                .map(e-> "error en el campo " + e.getField()+" "+e.getDefaultMessage())
                .collect(Collectors.toList());
        response.put("error", errors);
        return response;
    }

    @PutMapping("/image")
    public ResponseEntity<RestaurantDto> updateImage(@RequestParam("image") MultipartFile image,
                                                     @RequestParam("id") Integer id) throws IOException {

        return new ResponseEntity<>(service.updateImage(image, id), HttpStatus.OK);
    }

}

