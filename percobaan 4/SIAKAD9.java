import java.util.Scanner;

public class SIAKAD9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa: ");
        int jmlMhs = sc.nextInt();
        sc.nextLine();
        System.out.print("Jumlah mata kuliah: ");
        int jmlMatkul = sc.nextInt();
        sc.nextLine();

        int[][] nilai = new int[jmlMhs][jmlMatkul];
        String[] matkul = new String[jmlMatkul];

        for (int j = 0; j < jmlMatkul; j++) {
            System.out.print("Nama mata kuliah ke-" + (j+1) + ": ");
            matkul[j] = sc.nextLine();
        }

        for (int i = 0; i < jmlMhs; i++) {
            System.out.println("Mahasiswa " + (i+1));
            for (int j = 0; j < jmlMatkul; j++) {
                System.out.print("Nilai " + matkul[j] + ": ");
                nilai[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < jmlMhs; i++) {
            double rata = 0;
            for (int j = 0; j < jmlMatkul; j++) {
                rata += nilai[i][j];
            }
            System.out.println("Rata-rata Mahasiswa " + (i+1) + ": " + rata / jmlMatkul);
        }

        for (int j = 0; j < jmlMatkul; j++) {
            double rata = 0;
            for (int i = 0; i < jmlMhs; i++) {
                rata += nilai[i][j];
            }
            System.out.println("Rata-rata " + matkul[j] + ": " + rata / jmlMhs);
        }
    }
}
