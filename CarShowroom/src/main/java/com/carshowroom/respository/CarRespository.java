package com.carshowroom.respository;

import com.carshowroom.entity.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRespository extends JpaRepository<Car, Long> {
    Page<Car> findByModelContainingIgnoreCaseOrBrandContainingIgnoreCase(
            String model,
            String brand,
            Pageable pageable
    );
}
