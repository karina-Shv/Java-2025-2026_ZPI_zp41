package lab4;

import lab4.vehicles.Vehicle;
import lab4.humans.Human;

import java.util.ArrayList;
import java.util.List;

public class Road {

    private final List<Vehicle<? extends Human>> carsInRoad = new ArrayList<>();

    public void addCarToRoad(Vehicle<? extends Human> v) {
        carsInRoad.add(v);
    }

    public int getCountOfHumans() {
        int total = 0;
        for (Vehicle<?> v : carsInRoad) {
            total += v.getPassengers().size();
        }
        return total;
    }

    public void displayAllVehicles() {
        for (Vehicle<?> v : carsInRoad) {
            System.out.println(v + " -> " + v.getPassengers());
        }
    }

    public List<Vehicle<? extends Human>> getCars() {
        return carsInRoad;
    }
}
