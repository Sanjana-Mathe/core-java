package com.example.cars.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.cars.entity.Car;
import com.example.cars.repository.CarRepository;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    CarRepository repo;

    @PostMapping("/add")
    public Car addCar(@RequestBody Car car){

        return repo.save(car);

    }

    @GetMapping("/all")
    public List<Car> getAllCars(){

        return repo.findAll();

    }

    @GetMapping("/brand/{brand}")
    public List<Car> getCarsByBrand(@PathVariable String brand){

        return repo.findByBrand(brand);

    }

}