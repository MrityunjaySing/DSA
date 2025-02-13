package MultiDArray;

public class Maxrange {
    public static void main(String[] args) {
        int[] arr = {1, 3, 9, 23, 18,95,78,90,80};
        System.out.println(maxRange(arr, 1, 6));
    }
//    work edge case here like array , null
    static int maxRange(int[] arr, int start, int end){
        if(end>start){
            return -1;
        }
        if(arr == null){
            return -1;
        }
        int maxvalu = arr[start];
        for (int i = start; i <end; i++) {
            if(arr[i]>maxvalu){
                maxvalu = arr[i];
            }
        }
        return  maxvalu;
    }
}
