package Arrays;

public class SumOddEven {
    public static void main(String[] args) {
        int arr[] = {2,4,3,5,10};
        int count =0;
        int sumEven = 0;
        int sumOdd = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2 == 0){
                System.out.println("This is even num:"+arr[i]);
                sumEven += arr[i];
            }else {
                System.out.println("this is odd number:"+arr[i]);
                sumOdd +=arr[i];
            }
        }
        System.out.println("sum of even:"+sumEven+ " toctal count of even number"+count);
        System.out.println("sum of odd:"+sumOdd+ "total count of odd number"+count);
    }
}
