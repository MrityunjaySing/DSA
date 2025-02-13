package MultiDArray;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimesionalArray {
    public static void main(String[] args) {
        /*
        * 1 2 3
        * 4 5 6
        * 7 8 9
        * */
        Scanner sc = new Scanner(System.in);
        //int[][] arrs = new int[3][3];
//        int[][]arr={
//                {1, 2, 3},//0th index
//                {4, 5}, // 1st index
//                {6,7, 8,9}  //2nd index
//        };
        int[][] arrs = new int[3][3];
        System.out.println(arrs.length);
        for (int row = 0; row < arrs.length; row++) {
            for (int col = 0; col < arrs[row].length; col++) {
                arrs[row][col] = sc.nextInt();
            }
        }
        //output
//        for (int row = 0; row < arrs.length; row++) {
//            for (int col = 0; col < arrs[row].length; col++) {
//                System.out.print(arrs[row][col]+ " ");
//            }
//            System.out.println();
//        }

//        same as use
//        for (int row = 0; row < arrs.length; row++) {
//            System.out.println(Arrays.toString(arrs[row]));
//        }
        for (int[] a: arrs){
            System.out.println(Arrays.toString(a));
        }
    }
}
