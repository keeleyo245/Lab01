import java.util.Objects;
import java.util.Calendar;

public class Person {

    private String ID = "";
    private String firstName = "";
    private String lastName = "";
    private String title = "";
    private int yearOfBirth = 0;
    private static int IDSeed = 1;

    public Person(String ID, String firstName, String lastName, String title, int yearOfBirth) {
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;

        if (yearOfBirth < 1940 || yearOfBirth > 2010) {
            throw new IllegalArgumentException("Year of birth must be 1940–2010");
        }
        this.yearOfBirth = yearOfBirth;
    }

    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getYearOfBirth() { return yearOfBirth; }
    public void setYearOfBirth(int yearOfBirth) {
        if (yearOfBirth < 1940 || yearOfBirth > 2010) {
            throw new IllegalArgumentException("Year of birth must be 1940–2010");
        }
        this.yearOfBirth = yearOfBirth;
    }

    public String fullName() { return firstName + " " + lastName; }

    public String formalName() { return title + " " + fullName(); }

    public String getAge() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return String.valueOf(currentYear - yearOfBirth);
    }

    public String getAge(int year) {
        return String.valueOf(year - yearOfBirth);
    }

    public String toCSV() {
        return String.format("%s,%s,%s,%s,%d", ID, firstName, lastName, title, yearOfBirth);
    }

    public String toJSON() {
        return String.format("{\"ID\":\"%s\",\"firstName\":\"%s\",\"lastName\":\"%s\",\"title\":\"%s\",\"yearOfBirth\":%d}",
                ID, firstName, lastName, title, yearOfBirth);
    }

    public String toXML() {
        return String.format("<Person><ID>%s</ID><FirstName>%s</FirstName><LastName>%s</LastName><Title>%s</Title><YearOfBirth>%d</YearOfBirth></Person>",
                ID, firstName, lastName, title, yearOfBirth);
    }

    @Override
    public String toString() {
        return ID + " " + firstName + " " + lastName + " " + title + " " + yearOfBirth;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return yearOfBirth == person.yearOfBirth &&
                Objects.equals(ID, person.ID) &&
                Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(title, person.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID, firstName, lastName, title, yearOfBirth);
    }

    private String genIDNum() {
        StringBuilder newID = new StringBuilder("" + IDSeed);
        while (newID.length() < 8) {
            newID.insert(0, "0");
        }
        IDSeed++;
        return newID.toString();
    }
}
