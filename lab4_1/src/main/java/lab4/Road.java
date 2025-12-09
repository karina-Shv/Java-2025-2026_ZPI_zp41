package lab4;

import java.util.ArrayList;
import java.util.List;

public class Road {
    public List<Vehicle<? extends Human>> carsOnRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Human> car) {
        carsOnRoad.add(car);
    }

    public int getCountOfHumans() {
        int count = 0;
        for (Vehicle<? extends Human> v : carsOnRoad) {
            count += v.getOccupiedSeats();
        }
        return count;
    }

    public void displayAllVehicles() {
        for (Vehicle<? extends Human> v : carsOnRoad) {
            System.out.println(v);
        }
    }
}
