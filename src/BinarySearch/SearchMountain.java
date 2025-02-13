package BinarySearch;

public class SearchMountain {
    public static void main(String[] args) {

    }
  int search(int[] arr, int target) {
      int peak = peakIndexInMountainArray(arr);
      int firstTry = orderAgonsticBS(arr, target, 0, peak);
      if (firstTry != -1) {
          return firstTry;
      }
  // try to serch second half
      return orderAgonsticBS(arr, target, peak+1, arr.length-1);
  }
    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                // you are decressing part of he array
                // this may  be ans but look at left
                // this is why end!= mid - 1
                end = mid;
            } else {
                // you are assending part of the array
                start = mid + 1;// mid+1 > mid element
            }
        }
        // in the end start == end and pointing t the largest number
        // start and end are always trying to find max element in above 2 check
        return start;
    }

    static int orderAgonsticBS(int[] arr, int target, int start, int end){
//        find whether the arry is sorted in assending or desending
        boolean isAsc = arr[start]< arr[end];

        while(start<=end){
            //find the middle element
//            int mid = start+end/2;
            int mid = start + (end - start)/2;
            if(arr[mid] == target){
                return mid;
            }
            if(isAsc){
                if(target<arr[mid]){
                    end = mid-1;
                }else{
                    start = mid+1;
                }

            }else {
                if(target>arr[mid]){
                    end = mid - 1;
                }else {
                    start = mid+1;
                }
            }
        }
        return -1;
    }
}
