package BinarySearch;

public class OrerAgnosticBS {
    public static void main(String[] args) {
//        int[] arr = {-18,-10,-5,0,2,4,6,18,22,25,30,35};
        int[] arr = {99, 88, 77, 66, 55, 44, 33,22,11};
        int target = 44;
        int ans = orderAgonsticBS(arr, target);
        System.out.println(ans);
    }

    static int orderAgonsticBS(int[] arr, int target){
        int start =0;
        int end = arr.length-1;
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
