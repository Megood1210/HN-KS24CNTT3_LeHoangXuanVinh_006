package com.carshowroom.controller;

import com.carshowroom.dto.CarRequestDTO;
import com.carshowroom.dto.CarResponseDTO;
import com.carshowroom.service.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vi1/cars")
@RequiredArgsConstructor
public class CarController {
    private final CarService carService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarRequestDTO createCar(@Valid @RequestBody CarResponseDTO dto){
        return CarService.createCar(dto);
    }

    @GetMapping
    public Page<CarRequestDTO> getAllCars(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return carService.getAllCars(keyword, page, size);
    }

    @GetMapping("/id")
    public CarResponseDTO getCarById()
}
