package com.example.carproject.Controller;




import com.example.carproject.Entity.CarEntity;
import com.example.carproject.Service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {

    @Autowired
    private CarService service;


    // GET all cars
    @GetMapping
    public List<CarEntity> getCars() {
        return service.getAllCars();
    }


    // GET one car by ID
    @GetMapping("/{id}")
    public CarEntity getById(@PathVariable long id) {
        return service.getCarById(id);
    }
}

