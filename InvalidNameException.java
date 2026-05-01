// Exception untuk validasi nama
public class InvalidNameException extends Exception {

    // Konstruktor default
    public InvalidNameException() {
        super("Nama tidak boleh kosong!");
    }

    // Konstruktor dengan pesan custom
    public InvalidNameException(String message) {
        super(message);
    }
}