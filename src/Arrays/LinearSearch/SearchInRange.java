package Arrays.LinearSearch;

public class SearchInRange {
    static void main() {
int[] arr={18,12,17,-7,14,28};
int target = 14;
        System.out.println(linearSearch(arr,target,1,4));
    }
    static int linearSearch(int[] arr, int target,int start,int end) {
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
