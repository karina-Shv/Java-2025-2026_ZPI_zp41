package lab4;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    public void testBusBoardingAndDisembark() throws Exception {
        Bus bus = new Bus(2);
        OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");
        Firefighter f1 = new Firefighter("Tom");

        // Посадка пасажирів
        bus.boardPassenger(p1);
        bus.boardPassenger(f1);

        assertEquals(2, bus.getOccupiedSeats());
        assertTrue(bus.getPassengers().contains(p1));
        assertTrue(bus.getPassengers().contains(f1));

        // Висадка пасажирів
        bus.disembarkPassenger(p1);
        assertEquals(1, bus.getOccupiedSeats());
        assertFalse(bus.getPassengers().contains(p1));
    }

    @Test
    public void testFullBusException() throws Exception {
        Bus bus = new Bus(1);
        OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");
        Firefighter f1 = new Firefighter("Tom");

        bus.boardPassenger(p1);

        Exception exception = assertThrows(Exception.class, () -> {
            bus.boardPassenger(f1);
        });

        assertEquals("All seats are taken!", exception.getMessage());
    }

    @Test
    public void testPassengerNotInVehicleException() throws Exception {
        Taxi taxi = new Taxi(1);
        OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");

        Exception exception = assertThrows(Exception.class, () -> {
            taxi.disembarkPassenger(p1);
        });

        assertEquals("This passenger is not in the transport!", exception.getMessage());
    }

    @Test
    public void testFireTruckOnlyFirefighters() throws Exception {
        FireTruck truck = new FireTruck(2);
        Firefighter f1 = new Firefighter("Tom");
        // FireTruck можна посадити тільки пожежників
        truck.boardPassenger(f1);
        assertEquals(1, truck.getOccupiedSeats());

        // Спроба посадити звичайного пасажира не скомпілюється (generics)
        // OrdinaryPassenger p1 = new OrdinaryPassenger("Іван");
        // truck.boardPassenger(p1); // компілятор не дозволяє
    }

    @Test
    public void testPoliceCarOnlyPolicemen() throws Exception {
        PoliceCar car = new PoliceCar(2);
        Policeman po1 = new Policeman("Kate");
        car.boardPassenger(po1);
        assertEquals(1, car.getOccupiedSeats());

        // Спроба посадити іншого типу не компілюється
        // Firefighter f1 = new Firefighter("Петро");
        // car.boardPassenger(f1); // компілятор не дозволяє
    }

    @Test
    public void testRoadCountOfHumans() throws Exception {
        Road road = new Road();
        Bus bus = new Bus(2);
        Taxi taxi = new Taxi(1);
        OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");
        Firefighter f1 = new Firefighter("Tom");

        bus.boardPassenger(p1);
        bus.boardPassenger(f1);
        taxi.boardPassenger(p1);

        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);

        assertEquals(3, road.getCountOfHumans());
    }

    @Test
    public void testSerialization() throws Exception {
        Bus bus = new Bus(2);
        OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");
        Firefighter f1 = new Firefighter("Tom");
        bus.boardPassenger(p1);
        bus.boardPassenger(f1);

        String filename = "test_passengers.dat";
        FileUtils.savePassengersToFile(bus.getPassengers(), filename);

        List<Human> loaded = FileUtils.loadPassengersFromFile(filename);
        assertEquals(2, loaded.size());
        assertTrue(loaded.stream().anyMatch(h -> h.getName().equals("Sem")));
        assertTrue(loaded.stream().anyMatch(h -> h.getName().equals("Tom")));
    }
}
