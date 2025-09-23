public class PersonTest {
    public static void main(String[] args) {
        Person p = new Person("199084", "Keeley", "OBrien", "1st", 2005);

        System.out.println("Full Name: " + p.fullName());
        System.out.println("Formal Name: " + p.formalName());
        System.out.println("Age in 2025: " + p.getAge(2025));

        System.out.println("CSV: " + p.toCSV());
        System.out.println("JSON: " + p.toJSON());
        System.out.println("XML: " + p.toXML());
    }
}