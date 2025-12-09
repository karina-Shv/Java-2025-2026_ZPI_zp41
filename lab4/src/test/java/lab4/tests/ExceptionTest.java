package lab4.tests;

import lab4.humans.*;
import lab4.vehicles.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExceptionTest {

    @Test
    public void testOverCapacity() {
        Taxi taxi = new Taxi(1);
        taxi.boardPassenger(new OrdinaryPassenger());
        assertThrows(IllegalStateException.class, () -> {
            taxi.boardPassenger(new OrdinaryPassenger());
        });
    }

    @Test
    public void testUnboardNotPresent() {
        Bus bus = new Bus(3);
        OrdinaryPassenger p = new OrdinaryPassenger();
        assertThrows(IllegalArgumentException.class, () -> {
            bus.unboardPassenger(p);
        });
    }
}
