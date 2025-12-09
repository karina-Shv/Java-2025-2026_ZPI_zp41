package lab4;

import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        try {
            System.setErr(new PrintStream(System.err, true, "UTF-8"));
            PrintStream out = new PrintStream(System.out, true, "UTF-8");
            System.setOut(out);


            Bus bus = new Bus(5);
            Taxi taxi = new Taxi(2);
            FireTruck fireTruck = new FireTruck(2);
            PoliceCar policeCar = new PoliceCar(2);

            OrdinaryPassenger p1 = new OrdinaryPassenger("Sem");
            Firefighter f1 = new Firefighter("Tom");
            Policeman po1 = new Policeman("Kate");

            bus.boardPassenger(p1);
            bus.boardPassenger(f1);
            taxi.boardPassenger(po1);
            fireTruck.boardPassenger(f1);
            policeCar.boardPassenger(po1);

            Road road = new Road();
            road.addCarToRoad(bus);
            road.addCarToRoad(taxi);
            road.addCarToRoad(fireTruck);
            road.addCarToRoad(policeCar);

            System.out.println("Number of people on the road: " + road.getCountOfHumans());
            road.displayAllVehicles();

            FileUtils.savePassengersToFile(bus.getPassengers(), "bus_passengers.dat");

            System.out.println("Passengers from the file:");
            for (Human h : FileUtils.loadPassengersFromFile("bus_passengers.dat")) {
                System.out.println(h);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
