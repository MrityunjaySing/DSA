package Arrays.ArrayNew;

public class MaxValue {
    int max(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int element : arr) {
            if (element > max) {
                max = element;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        MaxValue obj = new MaxValue();
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(obj.max(arr)); // Output: 5
    }
}
