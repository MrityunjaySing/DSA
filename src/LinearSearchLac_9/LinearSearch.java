package LinearSearchLac_9;

public class LinearSearch {
    public static void main(String[] args) {

        int[] num = {23, 45, 1,5,8,19,-3,16,-11,28};
        int target =19;
        boolean ans = linearSearch3(num, target);
        System.out.println(ans);
    }
//    search in the array: return index if item found
//    otherwise if item not found return -1;

//    static int linearSearch(int[] arr, int target) {
//        if (arr.length == 0) {
//            return -1;
//        }
// run a for loop
//        for (int index = 0; index < arr.length; index++) {
//   che every index if it is = target
//            int element = arr[index];
//            if (element == target) {
//                return index;
//            }
//        }
//        return -1;
//    }

//  ===============  Here is return on element ==========

//        static int linearSearch2(int[] arr, int target) {
//            if (arr.length == 0) {
//                return -1;
//            }
//            for (int element : arr) {
//                if (element == target) {
//                    return element;
//                }
//            }
//            return Integer.MAX_VALUE;

//  ============== search target return true and false ==========
static boolean linearSearch3(int[] arr, int target) {
    if (arr.length == 0) {
        return false;
    }
    for (int element : arr) {
        if (element == target) {
            return true;
        }
    }
    return false;
        }
}
