package lab4;

import lab4.humans.Human;
import lab4.vehicles.Vehicle;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    public static void savePassengersOfVehicles(List<Vehicle<? extends Human>> vehicles,
                                                String fileName) throws Exception {

        List<Human> allPassengers = new ArrayList<>();

        for (Vehicle<? extends Human> v : vehicles)
            allPassengers.addAll(v.getPassengers());

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(allPassengers);
        }
    }
    public static List<Human> loadPassengers(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Human>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Файл ще не існує. Спочатку збережіть пасажирів.");
            return new ArrayList<>();
        } catch (Exception e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return new ArrayList<>();
        }
}

}
