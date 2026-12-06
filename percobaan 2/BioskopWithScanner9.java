import java.util.Scanner;

public class BioskopWithScanner9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        int pilihan;

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            if (pilihan == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan baris (1-4): ");
                    int baris = sc.nextInt();
                    System.out.print("Masukkan kolom (1-2): ");
                    int kolom = sc.nextInt();
                    sc.nextLine();

                    if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                        System.out.println("Baris/kolom tidak tersedia! Silakan masukkan lagi.");
                        continue;
                    }

                    if (penonton[baris-1][kolom-1] != null) {
                        System.out.println("Kursi sudah terisi oleh " + penonton[baris-1][kolom-1] + "! Masukkan baris dan kolom kembali.");
                        continue;
                    }

                    penonton[baris-1][kolom-1] = nama;
                    System.out.println("Penonton " + nama + " duduk di baris " + baris + " kolom " + kolom);
                    break;
                }
            } else if (pilihan == 2) {
                for (int i = 0; i < penonton.length; i++) {
                    String b1 = (penonton[i][0] != null) ? penonton[i][0] : "***";
                    String b2 = (penonton[i][1] != null) ? penonton[i][1] : "***";
                    System.out.println("Penonton baris ke-" + (i+1) + ": " + b1 + ", " + b2);
                }
            } else if (pilihan == 3) {
                System.out.println("Terima kasih!");
                break;
            } else {
                System.out.println("Menu tidak tersedia!");
            }
        }
    }
}
