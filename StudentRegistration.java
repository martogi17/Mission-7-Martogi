// Class untuk proses registrasi mahasiswa
public class StudentRegistration {

    public void register(String nama, int umur)
            throws InvalidNameException, InvalidAgeException {

        // VALIDASI NAMA
        if (nama == null || nama.length() == 0) {
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // VALIDASI UMUR
        if (umur < 16 || umur > 60) {
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Jika lolos validasi
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}