package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AllPositiveNumber {
    public static void main(String[] args) {
        int[] arr = {67, -4, 3, -5, 44};
        List<Integer> positiveNumbers = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
          int element = arr[i];
          if(element>=0){
             positiveNumbers.add(element);
          }
        }
        System.out.println(positiveNumbers);
    }
}
