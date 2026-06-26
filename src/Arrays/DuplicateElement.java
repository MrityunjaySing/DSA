package Arrays;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElement
{
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 5, 3, 6, 1};
        Set<Integer> uniqueElements = new HashSet<>();
        boolean isDuplicateFound = false;
        for (int i = 0; i < arr.length; i++) {
            if (uniqueElements.contains(arr[i])) {
                System.out.println("Duplicate element found: " + arr[i]);
                isDuplicateFound = true;
            } else {
                uniqueElements.add(arr[i]);
            }
        }
            if (!isDuplicateFound){
                System.out.println(-1);
            }

        }

}
