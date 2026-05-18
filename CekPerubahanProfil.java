import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class CekPerubahanProfil {

    // Method untuk membuat hash MD5 dari string
    public static String buatHashMD5(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(data.getBytes());

            // Konversi byte array ke format hexadecimal
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            System.out.println("Error: Algoritma MD5 tidak ditemukan.");
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   SISTEM CEK PERUBAHAN DATA PROFIL    ");
        System.out.println("         Menggunakan Hash MD5           ");
        System.out.println("========================================");

        // ── INPUT DATA AWAL ──────────────────────────────────────
        System.out.println("\n[STEP 1] Masukkan Data Profil Awal:");
        System.out.print("  Nama       : ");
        String namaAwal = scanner.nextLine();

        System.out.print("  Email      : ");
        String emailAwal = scanner.nextLine();

        System.out.print("  Nomor HP   : ");
        String hpAwal = scanner.nextLine();

        // Gabungkan semua data jadi satu string
        String dataAwal = namaAwal + emailAwal + hpAwal;

        // Buat hash MD5 dari data awal
        String hashAwal = buatHashMD5(dataAwal);

        System.out.println("\n[STEP 2] Hash MD5 Data Awal Dibuat:");
        System.out.println("  Hash Awal  : " + hashAwal);
        System.out.println("  (Hash ini disimpan sebagai referensi)\n");

        // ── INPUT DATA BARU ──────────────────────────────────────
        System.out.println("----------------------------------------");
        System.out.println("[STEP 3] Masukkan Data Profil Baru:");
        System.out.print("  Nama       : ");
        String namaBaru = scanner.nextLine();

        System.out.print("  Email      : ");
        String emailBaru = scanner.nextLine();

        System.out.print("  Nomor HP   : ");
        String hpBaru = scanner.nextLine();

        // Gabungkan data baru
        String dataBaru = namaBaru + emailBaru + hpBaru;

        // Buat hash MD5 dari data baru
        String hashBaru = buatHashMD5(dataBaru);

        // ── PERBANDINGAN HASH ─────────────────────────────────────
        System.out.println("\n[STEP 4] Perbandingan Hash MD5:");
        System.out.println("========================================");
        System.out.println("  Hash Lama  : " + hashAwal);
        System.out.println("  Hash Baru  : " + hashBaru);
        System.out.println("----------------------------------------");

        // Cek apakah hash sama atau berbeda
        if (hashAwal.equals(hashBaru)) {
            System.out.println("  STATUS     : DATA TIDAK BERUBAH ✓");
            System.out.println("  Keterangan : Profil user masih sama,");
            System.out.println("               tidak ada modifikasi.");
        } else {
            System.out.println("  STATUS     : DATA TELAH DIMODIFIKASI ✗");
            System.out.println("  Keterangan : Profil user telah berubah!");

            // Tampilkan field mana yang berubah
            System.out.println("\n  Detail Perubahan:");
            if (!namaAwal.equals(namaBaru)) {
                System.out.println("  - Nama     : '" + namaAwal + "' → '" + namaBaru + "'");
            }
            if (!emailAwal.equals(emailBaru)) {
                System.out.println("  - Email    : '" + emailAwal + "' → '" + emailBaru + "'");
            }
            if (!hpAwal.equals(hpBaru)) {
                System.out.println("  - Nomor HP : '" + hpAwal + "' → '" + hpBaru + "'");
            }
        }

        System.out.println("========================================");
        scanner.close();
    }
}