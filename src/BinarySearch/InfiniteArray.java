package BinarySearch;

public class InfiniteArray {
    public static void main(String[] args) {
     int[] arr = {3,5,7,9,10,90,
       100,130,140,160,170};
     int target = 10;
        System.out.println(findRange(arr, target));
    }
    static int findRange(int[] arr, int target){
//        find the range
//        first start with the box of size 2
        int start = 0;
        int end= 1;

//        condition for the target to lie in range
        while(target>arr[end]){
            int temp = end+1;
//            double box value
            // end = previous*2
            end = end + (end - start +1)*2;
            start = temp;
        }
        return binarySearch(arr, target, start, end);
    }
    static int binarySearch(int[] arr, int target, int start, int end){
        while(start<=end){
            //find the middle element
//            int mid = start+end/2;
            int mid = start + (end - start)/2;
            if(target<arr[mid]){
                end = mid-1;
            }else if(target>arr[mid]){
                start = mid+1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}
