package lab4.vehicles;

import lab4.humans.Human;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    protected int capacity;
    protected List<T> passengers = new ArrayList<>();
    public Vehicle(int capacity) {
        this.capacity = capacity;
    }
    public int getCapacity() { return capacity; }
    public int getOccupiedSeats() { return passengers.size(); }
    public List<T> getPassengers() { return passengers; }
    public void boardPassenger(T passenger) {
        if (passengers.size() >= capacity)
            throw new IllegalStateException("No free seats!");
        passengers.add(passenger);
    }
    public void unboardPassenger(T passenger) {
        if (!passengers.contains(passenger))
            throw new IllegalArgumentException("Passenger not in vehicle!");
        passengers.remove(passenger);
    }
    @Override
    public String toString() {
        return this.getClass().getSimpleName()
                + " (" + passengers.size() + "/" + capacity + ")";
    }
}
