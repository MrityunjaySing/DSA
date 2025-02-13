package Arrays;

public class SumOfNegativeNumbers {
    public static void main(String[] args) {
        int[] arr= {10, -23, 45, -10, 30};
        int ans = sumNegative(arr);
        System.out.println(ans);
    }
    static int sumNegative(int[] arr){
       int sum =0;
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            // sum of negative number
//            if(element<=-1){
//                sum += element;
//            }
            //sum positive number
            if (element>=0){
                sum += element;
            }
        }
        return sum;
    }

}
