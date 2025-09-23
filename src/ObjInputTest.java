public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObject sio = new SafeInputObject();

        // Test getNonZeroLenString
        String name = sio.getNonZeroLenString("Enter your name");
        System.out.println("You entered: " + name);

        // Test getInt
        int age = sio.getInt("Enter your age");
        System.out.println("Your age: " + age);

        // Test getRangedInt
        int grade = sio.getRangedInt("Enter your grade", 0, 100);
        System.out.println("Grade: " + grade);

        // Test getDouble
        double Pi = sio.getDouble("Enter Pi");
        System.out.println("Pi: " + Pi );

        // Test getRangedDouble
        double temp = sio.getRangedDouble("Enter temperature", -50, 150);
        System.out.println("Temperature: " + temp);

        // Test getYNConfirm
        boolean wantsPizza = sio.getYNConfirm("Do you want pizza");
        System.out.println("Wants pizza: " + wantsPizza);

        // Test getRegExString
        String email = sio.getRegExString("Enter your email", "^[A-Za-z0-9+_.-]+@(.+)$");
        System.out.println("Email: " + email);
    }
}