package BinarySearch;
//https://leetcode.com/problems/find-peak-element/description/
//https://leetcode.com/problems/peak-index-in-a-mountain-array/

//  same code apply two questions  leet code
public class Mountain {
    public static void main(String[] args) {

    }
    public int peakIndexInMountainArray(int[] arr) {
       int start =0;
       int end = arr.length-1;
       while(start< end){
           int mid = start + (end - start)/2;
           if(arr[mid] > arr[mid+1]){
               // you are decressing part of he array
               // this may  be ans but look at left
               // this is why end!= mid - 1
               end = mid;
           }else{
               // you are assending part of the array
               start = mid+1;// mid+1 > mid element
           }
       }
       // in the end start == end and pointing t the largest number
        // start and end are always trying to find max element in above 2 check
        return start;
    }
}
