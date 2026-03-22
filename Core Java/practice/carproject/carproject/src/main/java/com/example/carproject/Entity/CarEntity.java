package com.example.carproject.Entity;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "car")
@Getter
@Setter
@RequiredArgsConstructor

public class CarEntity {

    @Id
    private long id;
    private String brand;
    private int price;


}
