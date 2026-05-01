// Class utama
public class Main {
    public static void main(String[] args) {

        StudentRegistration student = new StudentRegistration();

        // 1. Data valid
        try {
            student.register("Sharon", 20);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 2. Nama kosong
        try {
            student.register("", 19);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. Umur tidak valid
        try {
            student.register("Tono", 14);
        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}