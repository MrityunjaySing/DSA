package Arrays.LinearSearch;

public class LinearSearch {
    static void main(String[] args) {
        int[] nums = {23, 45, 18, 19, 60, 34, 80, 92};
        int target = 60;
        int result = linearSearch1(nums, target);
        System.out.println(result);
    }
    static int linearSearch1(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int element: arr){
            if (element == target){
                return element;
            }
        }
        return -1;
    }

    //search the array:return the index if item found
    // otherwise return -1
    static int linearSearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        // run for loop
        for (int index = 0; index < arr.length; index++) {
            //check for element for every element if it is = target
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        return -1;
    }

}
