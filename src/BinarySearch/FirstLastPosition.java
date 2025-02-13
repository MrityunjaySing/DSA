package BinarySearch;

public class FirstLastPosition {
    public static void main(String[] args) {

    }

    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};
        // chek for first accurrence if target first
         ans[0] = seach(nums, target, true);
         if(ans[0]!=-1) {
             ans[1] = seach(nums, target, false);
         }
        return ans;
    }

    // this function just return the index value of target
    int seach(int[] nums, int target, boolean findStartIndex) {
        int ans = -1;
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            //find the middle element
//            int mid = start+end/2;
            int mid = start + (end - start) / 2;
            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
//                potential ans found
                ans = mid;
                if(findStartIndex){
                    end = mid-1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}

