import java.util.*;

class MatrixCreation {
    int[][] MatrixA;
    int[][] MatrixB;
    int row, col;

    void First_Matrix() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Row: ");
        row = sc.nextInt();
        System.out.print("Enter Number Of Column: ");
        col = sc.nextInt();

        MatrixA = new int[row][col];
        System.out.println("Enter elements For First Matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                MatrixA[i][j] = sc.nextInt();
            }
        }

        System.out.println("1st matrix is: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(MatrixA[i][j] + " ");
            }
            System.out.println();
        }
    }

    void Second_Matrix() {
        Scanner sc = new Scanner(System.in);
        MatrixB = new int[row][col]; // same size as MatrixA

        System.out.println("Enter elements For 2nd Matrix:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                MatrixB[i][j] = sc.nextInt();
            }
        }

        System.out.println("2nd matrix is: ");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(MatrixB[i][j] + " ");
            }
            System.out.println();
        }
    }

    void Addition() {
        int[][] sum = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                sum[i][j] = MatrixA[i][j] + MatrixB[i][j];
            }
        }

        System.out.println("Addition of two matrices:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class MatrixAddition {
    public static void main(String[] args) {
        MatrixCreation obj = new MatrixCreation();
        obj.First_Matrix();
        obj.Second_Matrix();
        obj.Addition();
    }
}
