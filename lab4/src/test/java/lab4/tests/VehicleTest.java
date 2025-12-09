package lab4.tests;

import lab4.humans.*;
import lab4.vehicles.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    public void testBoardingCorrectType() {
        FireTruck ft = new FireTruck(2);
        ft.boardPassenger(new Firefighter());
        assertEquals(1, ft.getOccupiedSeats());
    }

    @Test
    public void testWrongTypeRejected() {
        FireTruck ft = new FireTruck(2);
        assertThrows(ClassCastException.class, () -> {
            Vehicle v = ft;
            v.boardPassenger(new OrdinaryPassenger());
        });
    }

    @Test
    public void testTaxiAllowsAny() {
        Taxi taxi = new Taxi(2);
        taxi.boardPassenger(new OrdinaryPassenger());
        taxi.boardPassenger(new Policeman());
        assertEquals(2, taxi.getOccupiedSeats());
    }
}
