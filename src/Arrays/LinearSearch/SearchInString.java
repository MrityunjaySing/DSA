package Arrays.LinearSearch;

import java.util.Arrays;

public class SearchInString {
    static void main() {
        String name = "Mritynjay";
        char target = 'u';
        System.out.println(search(name,target));
      //  System.out.println(Arrays.toString(name.toCharArray()));
    }
    static boolean search1(String str , int target){
        if (str.length()==0){
            return false;
        }
        for (int ch: str.toCharArray()) {
            if (ch == target){
                return true;
            }
        }
        return false;
    }
    static boolean search(String str , int target){
        if (str.length()==0){
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (target == str.charAt(i)){
                return true;
            }
        }
        return false;
    }
}
