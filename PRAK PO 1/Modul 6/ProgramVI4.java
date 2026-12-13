import java.util.Scanner;

public class ProgramVI4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[][] matriks = new int[3][3];

        System.out.println("Masukkan nilai matriks 3x3:");

        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print("Elemen [" + i + "][" + j + "] = ");
                matriks[i][j] = input.nextInt();
            }
        }

        System.out.println("\nHasil Matriks:");

        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print(matriks[i][j] + "\t");
            }
            System.out.println();
        }

        input.close();
    }
}