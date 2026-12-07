import java.util.Scanner;

public class Survei9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden " + (i+1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Jawaban pertanyaan " + (j+1) + " (1-5): ");
                int jwb = sc.nextInt();
                while (jwb < 1 || jwb > 5) {
                    System.out.print("Jawaban harus 1-5! Masukkan lagi: ");
                    jwb = sc.nextInt();
                }
                survei[i][j] = jwb;
            }
        }

        System.out.println("\nRata-rata per responden:");
        for (int i = 0; i < 10; i++) {
            double total = 0;
            for (int j = 0; j < 6; j++) {
                total += survei[i][j];
            }
            System.out.printf("Responden %d: %.2f%n", i+1, total / 6.0);
        }

        System.out.println("\nRata-rata per pertanyaan:");
        for (int j = 0; j < 6; j++) {
            double total = 0;
            for (int i = 0; i < 10; i++) {
                total += survei[i][j];
            }
            System.out.printf("Pertanyaan %d: %.2f%n", j+1, total / 10.0);
        }
    }
}
