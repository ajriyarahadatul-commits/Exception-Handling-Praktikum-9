// File 2: LatihanCustomException.java
import java.util.Scanner;

public class LatihanCustomException {

    // 'throws InvalidAgeException' sudah tidak wajib ditulis di sini
    public static void verifikasiPemilih(int usia) {
        if (usia < 17) {
            throw new InvalidAgeException(
                "Usia " + usia + " belum cukup. Minimal 17 tahun untuk memilih."
            );
        }
        System.out.println("Pemilih dengan usia " + usia + " diperbolehkan memilih.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan usia Anda: ");
        try {
            int usia = Integer.parseInt(sc.nextLine());
            verifikasiPemilih(usia);
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
        } catch (InvalidAgeException e) {
            // Bagian catch ini sekarang opsional (kalau dihapus pun kode tetap bisa di-run)
            System.out.println("GAGAL VERIFIKASI: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}