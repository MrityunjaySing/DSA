package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class InputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int[] arr = new int[5];
//        arr[0]=23;
//        arr[1]=25;
//        arr[2]=29;
//        arr[3]=30;
//        arr[4]=40;
//        System.out.println(arr[3]);
//        for(int i =0; i<arr.length;i++) {
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//        output: [23, 45, 12, 65, 78]

//        for(int i =0; i<arr.length;i++) {
//            System.out.print(arr[i]+" ");
//        }
//        for (int num : arr){
//            System.out.print(num+" ");//number represent in array
//        }


//        ========= Array of an object =================
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++) {
            str[i]= sc.next();
        }
        System.out.println(Arrays.toString(str));
//        modify
        str[1] = "satyam";
        System.out.println(Arrays.toString(str));
    }
}
