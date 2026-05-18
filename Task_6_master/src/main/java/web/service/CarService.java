package web.service;

import model.Car;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private List<Car> cars;

    public CarService() {
        cars = new ArrayList<Car>();
        cars.add(new Car("Toyota", "Camry", 2020));
        cars.add(new Car("Honda", "Civic", 2021));
        cars.add(new Car("Ford", "Focus", 2019));
        cars.add(new Car("BMW", "X5", 2022));
        cars.add(new Car("Mercedes", "E-Class", 2021));
    }

    public List<Car> getCars() {
        return cars;
    }

}
