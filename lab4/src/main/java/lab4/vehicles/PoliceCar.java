package lab4.vehicles;

import lab4.humans.Policeman;

public class PoliceCar extends Vehicle<Policeman> {
    public PoliceCar(int capacity) {
        super(capacity);
    }

    @Override
    public void boardPassenger(Policeman p) {
        super.boardPassenger(p);
    }
}
