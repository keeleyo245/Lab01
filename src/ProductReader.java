import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        ArrayList<Product> products = new ArrayList<>();
        final int FIELDS_LENGTH = 4;

        try {
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                Path file = chooser.getSelectedFile().toPath();

                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String rec;
                    int line = 0;

                    System.out.printf("%-8s %-20s %-30s %-10s\n", "ID", "Name", "Description", "Cost");
                    System.out.println("==========================================================================");

                    while ((rec = reader.readLine()) != null) {
                        line++;
                        System.out.printf("\nLine %4d %-60s", line, rec);

                        String[] fields = rec.split(",");
                        if (fields.length == FIELDS_LENGTH) {
                            String id = fields[0].trim();
                            String name = fields[1].trim();
                            String description = fields[2].trim();
                            double cost = Double.parseDouble(fields[3].trim());

                            System.out.printf("\n%-8s %-20s %-30s %10.2f",
                                    id, name, description, cost);

                            products.add(new Product(id, name, description, cost));
                        } else {
                            System.out.println("Found a record that may be corrupt.");
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}