package Arrays;

public class SerchAnElement {
    public static void main(String[] args) {
        int[] arr =  {10, 20, 30, 40, 50};
        int target = 30;
        int position =-1;
        for (int i = 0; i < arr.length; i++) {
            if(target == arr[i]){
                position = i;
                break;
            }
        }
        if (position !=-1){
            System.out.println("Element found the position:"+(position + 1));
            System.out.println("Element is found the index:"+position);
        }else{
            System.out.println("Element is not found in array");
        }
    }
}
