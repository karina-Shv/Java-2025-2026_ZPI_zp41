package lab4.vehicles;

import lab4.humans.Firefighter;

public class FireTruck extends Vehicle<Firefighter> {

    public FireTruck(int capacity) {
        super(capacity);
    }

    @Override
    public void boardPassenger(Firefighter p) {
        super.boardPassenger(p);
    }
}
