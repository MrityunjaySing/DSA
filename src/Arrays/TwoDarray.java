package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDarray {
    public static void main(String[] args) {
        int[][] matrix = new int[3][3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

//        System.out.println("2D Array (Matrix):");
//        for (int i = 0; i < matrix.length; i++) {
//            for (int j = 0; j < matrix[i].length; j++) {
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println();
       //
        //}
//        for (int i = 0; i< matrix.length; i++) {
//            System.out.println(Arrays.toString(matrix[i]));
//        }
        System.out.println("2D Array (Matrix):");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
