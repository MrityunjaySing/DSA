package Arrays;

import java.util.Arrays;

public class DeleteDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {10, 10, 20, 20, 30};
        int n = arr.length;
        int[] unqArray = new int[n];
        int j =0;

        for (int i = 0; i <n-1; i++) {
            if(arr[i] != arr[i+1]) {
                unqArray[j++]=arr[i];
            }
        }
        unqArray[j++] = arr[n - 1];// adding last element
        System.out.println("Array with duplicate elements: " + Arrays.toString(arr));
        System.out.print("Array after deleting duplicate elements: [");
        for (int k = 0; k < j; k++) {
            System.out.print(unqArray[k]);
            if (k < j - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
