package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ThirdLargestNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Array must have at least 3 elements");
            return;
        }

        // Step 2: Array input
        int[] arr = new int[n];
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Sort array
        Arrays.sort(arr);

        // Step 4: 3rd largest element
        System.out.println("3rd Largest Number: " + arr[n - 3]);

        sc.close();
    }
}
