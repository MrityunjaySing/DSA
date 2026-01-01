package Arrays;
// This program prints all even numbers from an array
public class AllEven {
    public static void main(String[] args) {
        int arr[] ={23,45,89,34,12};
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if(element % 2==0){
                System.out.println("This is even number"+element);
            }
        }
    }
}
