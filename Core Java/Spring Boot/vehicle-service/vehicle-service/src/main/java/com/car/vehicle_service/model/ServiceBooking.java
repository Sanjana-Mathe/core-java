package com.car.vehicle_service.model;



import jakarta.persistence.*;

@Entity
@Table(name="service_booking")
public class ServiceBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customerName;
    private String vehicleNumber;
    private String vehicleType;
    private String serviceType;
    private String bookingDate;
    private String status;

    public ServiceBooking(){}

    public ServiceBooking(String customerName,String vehicleNumber,String vehicleType,
                          String serviceType,String bookingDate,String status){

        this.customerName=customerName;
        this.vehicleNumber=vehicleNumber;
        this.vehicleType=vehicleType;
        this.serviceType=serviceType;
        this.bookingDate=bookingDate;
        this.status=status;
    }

    // getters and setters


    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}