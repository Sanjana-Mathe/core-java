package com.example.cars.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cars.entity.Car;
import java.util.List;

public interface CarRepository extends JpaRepository<Car,Integer>{

    List<Car> findByBrand(String brand);

}