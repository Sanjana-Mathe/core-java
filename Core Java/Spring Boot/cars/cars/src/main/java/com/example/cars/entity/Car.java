package com.example.cars.entity;



import jakarta.persistence.*;

@Entity
@Table(name="cars")

public class Car {

    @Id    // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String brand;
    private String model;
    private int year;
    private double price;

    public Car() {}

    public Car(String brand,String model,int year,double price){
        this.brand=brand;
        this.model=model;
        this.year=year;
        this.price=price;
    }

    public int getId(){ return id; }

    public String getBrand(){ return brand; }

    public String getModel(){ return model; }

    public int getYear(){ return year; }

    public double getPrice(){ return price; }

    public void setId(int id){ this.id=id; }

    public void setBrand(String brand){ this.brand=brand; }

    public void setModel(String model){ this.model=model; }

    public void setYear(int year){ this.year=year; }

    public void setPrice(double price){ this.price=price; }

}