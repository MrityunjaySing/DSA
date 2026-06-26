package Arrays;

public class PairOfArray{

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        int low = 0;
        int sum=9;
        int high = arr1.length - 1;
        while (low < high) {
            if (arr1[low]+arr1[high]>sum){
                high--;
            } else if (arr1[low]+arr1[high]<sum) {
                low++;
            } else if (arr1[low]+arr1[high]==sum) {
                low++;
                high--;
                System.out.println("Pair is: "+arr1[low]+" , "+arr1[high]);
            }
        }

    }
}