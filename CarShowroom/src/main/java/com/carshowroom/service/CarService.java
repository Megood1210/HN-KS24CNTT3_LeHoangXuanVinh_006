package com.carshowroom.service;

import com.carshowroom.dto.CarRequestDTO;
import com.carshowroom.dto.CarResponseDTO;
import com.carshowroom.entity.Car;
import com.carshowroom.respository.CarRespository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarService {
    private static final CarRespository carRespository = null;

    public static CarRequestDTO createCar(@Valid CarResponseDTO requestDTO){
        Car car = new Car();

        car.setModel(requestDTO.getModel());
        car.getBrand();
        car.setPrice(requestDTO.getPrice());
        car.setStatus(requestDTO.getStatus());

        return mapToResponse(carRespository.save(car));
    }

    public Page<CarRequestDTO> getAllCars(String keyword, int page, int size){
        Page<Car> carPage = carRespository.findByModelContainingIgnoreCaseOrBrandContainingIgnoreCase(
                keyword == null ? "" : keyword,
                keyword == null ? "" : keyword,
                PageRequest.of(page,size)
        );
        return carPage.map(this::mapToResponse);
    }

    public CarRequestDTO getCarById(Long id){
        Car car = carRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " +  id) );

        return mapToResponse(car);
    }

    public CarRequestDTO updateCar(Long id, CarRequestDTO requestDTO){
        Car car = carRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " +  id) );

        car.setModel(requestDTO.getModel());
        car.getBrand();
        car.setPrice(requestDTO.getPrice());
        car.setStatus(requestDTO.getStatus());

        return mapToResponse(carRespository.save(car));
    }

    public CarRequestDTO patchCar(Long id, CarRequestDTO requestDTO){
        Car car = carRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " +  id) );

        if(requestDTO.getModel() != null){
            car.setModel(requestDTO.getModel());
        }

        if(requestDTO.getBrand() != null){
            car.setBrand(requestDTO.getBrand());
        }

        if(requestDTO.getPrice() != null){
            car.setPrice(requestDTO.getPrice());
        }

        if(requestDTO.getStatus() != null){
            car.setStatus(requestDTO.getStatus());
        }

        return mapToResponse(carRespository.save(car));
    }

    public void deleteCar(Long id){
        Car car = carRespository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " +  id) );

        car.setIsDeleted(true);
        carRespository.save(car);
    }

    private static CarRequestDTO mapToResponse(Car car){
        return  new CarRequestDTO(
                car.getId(),
                car.getModel(),
                car.getBrand(),
                car.getPrice(),
                car.getStatus()
        );
    }
}

