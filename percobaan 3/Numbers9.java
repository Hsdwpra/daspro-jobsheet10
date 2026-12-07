import java.util.Arrays;

public class Numbers9 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];

        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        myNumbers[0][0] = 10;
        myNumbers[0][4] = 100;
        myNumbers[1][1] = 20;
        myNumbers[2][0] = 30;

        System.out.println(Arrays.toString(myNumbers[0]));
        System.out.println(Arrays.toString(myNumbers[1]));
        System.out.println(Arrays.toString(myNumbers[2]));

        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers[i].length; j++) {
                System.out.print(myNumbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}
