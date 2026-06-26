package Arrays.ArrayNew;

public class CountNumberOfOccurence {
    static  int numberOfOcc(int[] arr, int x) {
        int count = 0;
        for (int occ : arr) {
            if (occ == x) {
                count++;
            }
        }
            return count;

    }

   public  static void main(String[] args) {
        int [] arr = {1,2,3,4,5,3,6,7,3,3};
       int result =  numberOfOcc(arr,3);
        System.out.println(result);
    }
}
