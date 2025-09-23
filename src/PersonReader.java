import javax.swing.JFileChooser;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        ArrayList<Person> perps = new ArrayList<>();
        final int FIELDS_LENGTH = 5;

        try {
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                Path file = chooser.getSelectedFile().toPath();

                try (BufferedReader reader = Files.newBufferedReader(file)) {
                    String rec;
                    int line = 0;

                    while ((rec = reader.readLine()) != null) {
                        line++;
                        System.out.printf("\nLine %4d %-60s", line, rec);

                        String[] fields = rec.split(",");
                        if (fields.length == FIELDS_LENGTH) {
                            String id        = fields[0].trim();
                            String firstName = fields[1].trim();
                            String lastName  = fields[2].trim();
                            String title     = fields[3].trim();
                            int yearOfBirth  = Integer.parseInt(fields[4].trim());

                            System.out.printf("\n%-8s%-25s%-25s%-6s%6d",
                                    id, firstName, lastName, title, yearOfBirth);

                            perps.add(new Person(id, firstName, lastName, title, yearOfBirth));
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