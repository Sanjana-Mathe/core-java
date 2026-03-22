package com.example.carproject.Service.impl;



import com.example.carproject.Entity.CarEntity;
import com.example.carproject.Repository.CarRepository;
import com.example.carproject.Service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    @Autowired
    private CarRepository repo;

    @Override
    public List<CarEntity> getAllCars() {
        return repo.findAll();
    }

    @Override
    public CarEntity getCarById(long id) {

        return repo.findById(id).orElse(null);
    }
}
