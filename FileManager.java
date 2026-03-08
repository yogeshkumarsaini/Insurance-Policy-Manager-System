import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveCustomers(ArrayList<Customer> customers) {

        try {
            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream("customers.dat"));

            oos.writeObject(customers);
            oos.close();

        } catch(Exception e) {
            System.out.println("Error saving file");
        }
    }

    public static ArrayList<Customer> loadCustomers() {

        try {
            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream("customers.dat"));

            return (ArrayList<Customer>) ois.readObject();

        } catch(Exception e) {
            return new ArrayList<>();
        }
    }
}