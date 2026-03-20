package Arrays.LinearSearch;

import java.util.Arrays;

public class SearchIn2DArray {
    static void main(String[] args) {
       int[][] arr = {{23, 4, 1},
               {18,12,3,9},
               {87,34,90,56},
               {18,12}
       };
       int target = 90;
       int[] ans=search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));
    }
    static int[] search(int[][] arr,int target){
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if(arr[row][col]==target){
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1, -1};
    }
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE;
        for (int[] data :arr){
            for (int element :data){
                if (element>max){
                    max = element;
                }
            }
        }
        return max;
    }

}
