package CyclicSort;

import java.util.Arrays;

public class arr1
{
    public static int missingNO()
    {
        int [] arr = {3,0,1};
        int len = arr.length ;
        Arrays.sort(arr);
        int sum = (len*(len+1))/2;
        int arrsum =  0 ;
        for(int i = 0 ; i<len ; i++)
        {
            arrsum += arr[i];
        }
        return  (sum - arrsum);

    }
    public static void main(String [] args)
    {
        int diff = missingNO();
        System.out.println(diff);
    }
}