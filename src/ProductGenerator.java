import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.*;
import java.io.*;
import static java.nio.file.StandardOpenOption.CREATE;

public class ProductGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        SafeInputObject sio = new SafeInputObject();
        ArrayList<Product> products = new ArrayList<>();
        boolean done;

        do {
            String ID = sio.getNonZeroLenString("Enter product ID");
            String name = sio.getNonZeroLenString("Enter product name");
            String description = sio.getNonZeroLenString("Enter product description");
            double cost = sio.getDouble("Enter product cost");

            products.add(new Product(ID, name, description, cost));

            done = sio.getYNConfirm("Are you done?");
        } while (!done);

        for (Product p : products) {
            System.out.println(p.toCSV());
        }

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = workingDirectory.toPath().resolve("Product.Test.Data.txt");

        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Product p : products) {
                writer.write(p.toCSV());
                writer.newLine();
            }
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}