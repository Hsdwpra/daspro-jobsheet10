import java.util.Scanner;

public class BioskopWithScanner9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        String nama, next;

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = sc.nextLine();
            System.out.print("Masukkan baris: ");
            int baris = sc.nextInt();
            System.out.print("Masukkan kolom: ");
            int kolom = sc.nextInt();
            sc.nextLine();

            penonton[baris-1][kolom-1] = nama;
            System.out.print("Input penonton lain? y/n: ");
            next = sc.next();
            sc.nextLine();
            if (next.equalsIgnoreCase("n")) {
                break;
            }
        }

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton baris ke-" + (i+1) + ": " + String.join(", ", penonton[i]));
        }
    }
}
