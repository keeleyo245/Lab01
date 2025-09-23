public class ProductTest {
    public static void main(String[] args) {
        Product p = new Product("77556", "Mazda3", "Mazda Car, 2012 Hatchback", 8999.0);

        System.out.println("ID: " + p.getID());
        System.out.println("Name: " + p.getName());
        System.out.println("Description: " + p.getDescription());
        System.out.println("Cost: $" + p.getCost());

        System.out.println("CSV: " + p.toCSV());
        System.out.println("JSON: " + p.toJSON());
        System.out.println("XML: " + p.toXML());
    }
}
