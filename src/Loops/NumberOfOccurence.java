package Loops;

public class NumberOfOccurence {
    public static void main(String[] args) {
     int n = 45875;
        System.out.println("Original value is :"+n);
     int key = 5;
     int count =0;
     while(n>0){
         int rem = n%10;
         if(rem == key){
             count++;
         }
         n = n/10;
     }
        System.out.println("Number of Occurence: "+count);
    }
}
