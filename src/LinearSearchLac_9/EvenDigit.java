package LinearSearchLac_9;

public class EvenDigit {
    public static void main(String[] args) {
 int[] nums = {12,345,2,6,7896};
//        System.out.println(findNumber(nums));
        System.out.println(digits2(-345789));
    }
    static int findNumber(int[] nums){
        int count = 0;
        for (int num : nums){
            if(even(num)){
              count++;
            }
        }
        return count;
    }

//    function to check whether a number contains even digit or not
    private static boolean even(int num) {
           int numberofDigits =digits2(num);
           /*if(numberofDigits %2 == 0){
               return true;
           }
           return false;*/
        return numberofDigits % 2 ==0;
    }
    static int digits2(int num){
        if(num<0){
            num = num*-1;
        }
        return (int)(Math.log10(num))+1;
    }

//    static int digits(int num){
//        if(num<0){
//            num = num*-1;
//        }
//        if(num == 0){
//            return 1;
//        }
//        int count =0;
//        while(num>0){
//            count++;
//            num = num/10;
//        }
//        return count;
//    }
}
