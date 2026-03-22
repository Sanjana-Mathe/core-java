package com.example.carproject.Service;



import com.example.carproject.Entity.CarEntity;
import java.util.List;

public interface CarService {
    List<CarEntity> getAllCars();
    CarEntity getCarById(long id);
}

