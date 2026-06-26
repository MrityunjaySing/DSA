package Arrays.ArrayNew;

public class SumOfArray {
    int sum(int[] arr) {
        int sum = 0;
        for (int element : arr) {
            sum += element;
        }
        return sum;
    }
        public static void main(String[] args) {
            SumOfArray obj = new SumOfArray();
            int[] arr = {1, 2, 3, 4, 5};
            System.out.println(obj.sum(arr)); // Output: 15
        }
}
