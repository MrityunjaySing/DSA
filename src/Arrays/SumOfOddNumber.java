package Arrays;

public class SumOfOddNumber {
    public static void main(String[] args) {
        int arr[] = {12, 34, 59, 45, 22};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int elemnt = arr[i];
            if (elemnt % 2 != 0) {
                sum +=elemnt;
                System.out.println("sum of odd:"+sum);
               // System.out.println("This odd number:" + elemnt);
            }

        }
    }
}
