package LinearSearchLac_9;

public class SearchRange {
    public static void main(String[] args) {
        int[] arr = {10,23,43,56,20,70,44};
        int target = 56;
        System.out.println(linearSearch(arr, target,1,5));
    }
        static int linearSearch(int[] arr, int target ,int start, int end) {
        if (arr.length == 0) {
            return -1;
        }

        for (int index = start; index <=end; index++) {
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        return -1;
       }
    }

