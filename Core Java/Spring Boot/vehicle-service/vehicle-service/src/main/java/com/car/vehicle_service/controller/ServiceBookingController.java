package com.car.vehicle_service.controller;



import java.util.List;

import com.car.vehicle_service.model.ServiceBooking;
import com.car.vehicle_service.service.ServiceBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@CrossOrigin
@RequestMapping("/api/service")
public class ServiceBookingController {

    @Autowired
    ServiceBookingService service;

    @PostMapping("/add")
    public ServiceBooking addBooking(@RequestBody ServiceBooking booking){
        return service.saveBooking(booking);
    }

    @GetMapping("/all")
    public List<ServiceBooking> getAll(){
        return service.getAllBookings();
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteBooking(id);
        return "Booking Deleted";
    }
}
