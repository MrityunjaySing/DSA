package MultiDArray;

public class Max {
    public static void main(String[] args) {
        int[] arr = {1, 3, 9, 23, 18};
        System.out.println(max(arr));
    }
    static int max(int[] arr){
        int maxvalu = arr[0];
        for (int i = 1; i < arr.length; i++) {
           if(arr[i]>maxvalu){
               maxvalu = arr[i];
           }
        }
        return  maxvalu;
    }
}
