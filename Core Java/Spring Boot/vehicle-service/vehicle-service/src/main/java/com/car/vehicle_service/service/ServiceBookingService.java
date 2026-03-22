package com.car.vehicle_service.service;



import java.util.List;

import com.car.vehicle_service.model.ServiceBooking;
import com.car.vehicle_service.repository.ServiceBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ServiceBookingService {

    @Autowired
    ServiceBookingRepository repo;

    public ServiceBooking saveBooking(ServiceBooking booking){
        return repo.save(booking);
    }

    public List<ServiceBooking> getAllBookings(){
        return repo.findAll();
    }

    public void deleteBooking(int id){
        repo.deleteById(id);
    }
}