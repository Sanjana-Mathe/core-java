package com.example.carproject.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.carproject.Entity.CarEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<CarEntity, Long> {
}
