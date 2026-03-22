package com.car.vehicle_service.repository;



import com.car.vehicle_service.model.ServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ServiceBookingRepository extends JpaRepository<ServiceBooking,Integer>{

}