// Exception untuk validasi umur
public class InvalidAgeException extends Exception {

    // Konstruktor default
    public InvalidAgeException() {
        super("Umur tidak memenuhi syarat Universitas!");
    }

    // Konstruktor dengan pesan custom
    public InvalidAgeException(String message) {
        super(message);
    }
}