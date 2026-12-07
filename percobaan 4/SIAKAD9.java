import java.util.Scanner;

public class SIAKAD9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] nilai = new int[4][3];
        String[] matkul = {"Dasar Pemrograman", "Matematika", "CTPS"};

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Mahasiswa " + (i+1));
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai " + matkul[j] + ": ");
                nilai[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < nilai.length; i++) {
            double rata = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                rata += nilai[i][j];
            }
            System.out.println("Rata-rata Mahasiswa " + (i+1) + ": " + rata / nilai[i].length);
        }

        for (int j = 0; j < nilai[0].length; j++) {
            double rata = 0;
            for (int i = 0; i < nilai.length; i++) {
                rata += nilai[i][j];
            }
            System.out.println("Rata-rata " + matkul[j] + ": " + rata / nilai.length);
        }
    }
}
