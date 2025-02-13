package Arrays;

public class AllOdd {
    public static void main(String[] args) {
        int arr[] = {23, 45, 67, 34, 78};
        for (int i = 0; i < arr.length; i++) {
            int elemnt = arr[i];
            if(elemnt % 2!=0){
                System.out.println("This odd number:"+elemnt);
            }
        }
    }
}
