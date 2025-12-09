package lab4;

import java.io.*;
import java.util.List;

public class FileUtils {

    public static <T extends Human> void savePassengersToFile(List<T> passengers, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(passengers);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Human> List<T> loadPassengersFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        }
    }
}
