package com.example.carado2.service;

import com.example.carado2.model.Car;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CarServiceImpl implements CarService {

    private final Map<Long, Car> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    @Override
    public Car save(Car car) {
        long id = seq.getAndIncrement();
        car.setId(id);
        store.put(id, car);
        return car;
    }

    @Override
    public List<Car> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Car> update(Long id, Car car) {
        Car existing = store.get(id);
        if (existing == null) return Optional.empty();
        car.setId(id);
        store.put(id, car);
        return Optional.of(car);
    }

    @Override
    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
