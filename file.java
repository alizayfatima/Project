
import java.io.*;
import java.util.*;

// Data file mein save/load karta hai, taake program band hone par data na jaye
public class file {

    public static void save(Hospital hospital, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(hospital);
        }
    }

    public static Hospital load(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            return new Hospital(); // pehli baar chalane par nayi hospital
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (Hospital) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Data file load nahi hui, nayi shuru kar rahe hain.");
            return new Hospital();
        }
    }
}
