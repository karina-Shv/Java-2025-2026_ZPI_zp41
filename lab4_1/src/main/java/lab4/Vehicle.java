package lab4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> implements Serializable {
    protected int maxSeats;
    protected List<T> passengers;

    public Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
        this.passengers = new ArrayList<>();
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void boardPassenger(T passenger) throws Exception {
        if (passengers.size() >= maxSeats) {
            throw new Exception("All seats are taken!");
        }
        passengers.add(passenger);
    }

    public void disembarkPassenger(T passenger) throws Exception {
        if (!passengers.remove(passenger)) {
            throw new Exception("This passenger is not in the transport!");
        }
    }

    public List<T> getPassengers() {
        return passengers;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [maxSeats=" + maxSeats +
                ", occupied=" + getOccupiedSeats() + ", passengers=" + passengers + "]";
    }
}

