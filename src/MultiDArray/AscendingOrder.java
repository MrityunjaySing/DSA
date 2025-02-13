package MultiDArray;

import java.util.Arrays;

public class AscendingOrder {
    public static void main(String[] args) {
        int[] arr = {23, 5, 67, 20, 3, 30, 79, 3, 70, 2};
        ascendingOrder(arr);
        System.out.println(Arrays.toString(arr));
    }
    static boolean ascendingOrder(int[] arr ){
        for (int i = 0; i < arr.length; i++) {
            Arrays.sort(arr);
        }
        return false;
    }
}
