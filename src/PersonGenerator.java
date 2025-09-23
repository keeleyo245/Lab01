import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.*;
import java.io.*;
import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // static-style helper
        ArrayList<Person> people = new ArrayList<>();

        // object-style helper
        SafeInputObject sio = new SafeInputObject();

        boolean done;
        do {
            // --- Static SafeInput calls ---
            String ID        = SafeInput.getNonZeroLenString(in, "Enter ID");
            String firstname = SafeInput.getNonZeroLenString(in, "Enter first name");

            // --- Object SafeInput calls ---
            String lastname  = sio.getNonZeroLenString("Enter last name");
            String title     = sio.getNonZeroLenString("Enter title");
            int yearOfBirth  = sio.getRangedInt("Enter year of birth", 1000, 9999);

            people.add(new Person(ID, firstname, lastname, title, yearOfBirth));

            done = SafeInput.getYNConfirm(in, "Are you done");
        } while (!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = workingDirectory.toPath().resolve("Person.Test.Data.txt");

        try (BufferedWriter writer =
                     Files.newBufferedWriter(file, CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Person p : people) {
                writer.write(p.toCSV());
                writer.newLine();
            }
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}