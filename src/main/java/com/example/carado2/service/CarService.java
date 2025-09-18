package com.example.carado2.service;

import com.example.carado2.model.Car;
import java.util.List;
import java.util.Optional;

public interface CarService {
    Car save(Car car);
    List<Car> findAll();
    Optional<Car> update(Long id, Car car);
    boolean deleteById(Long id);
}
