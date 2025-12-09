package lab4;

import lab4.humans.*;
import lab4.vehicles.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Bus bus = new Bus(5);
        Taxi taxi = new Taxi(2);
        FireTruck fireTruck = new FireTruck(2);
        PoliceCar policeCar = new PoliceCar(2);

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        try (Scanner sc = new Scanner(System.in, "UTF-8")) {
            while (true) {
                System.out.println("""
                        === MENU ===
                        1. Board passengers
                        2. Show vehicles
                        3. Count humans on road
                        4. Save all passengers to file
                        5. Load passengers from file
                        0. Exit
                        """);

                switch (sc.nextLine()) {

                    case "1" -> {
                        bus.boardPassenger(new OrdinaryPassenger());
                        taxi.boardPassenger(new OrdinaryPassenger());
                        fireTruck.boardPassenger(new Firefighter());
                        policeCar.boardPassenger(new Policeman());
                    }

                    case "2" -> road.displayAllVehicles();

                    case "3" -> System.out.println("Total humans: " + road.getCountOfHumans());

                    case "4" -> {
                        FileUtils.savePassengersOfVehicles(road.getCars(), "all_passengers.dat");
                        System.out.println("Saved.");
                    }

                    case "5" -> {
                        System.out.println("Loaded:");
                        for (Human h : FileUtils.loadPassengers("all_passengers.dat"))
                            System.out.println(h);
                    }

                    case "0" -> {
                        System.out.println("Bye!");
                        return;
                    }
                }
            }
        }
    }
}
