package String;

public class Palindrome {

    public static void main(String[] args) {
        String str = "abca";
        if (validPalindrome(str)) {
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }
    public  static boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) == s.charAt(right)) {

                left++;
                right--;

            } else {

                return check(s, left + 1, right)
                        || check(s, left, right - 1);
            }
        }

        return true;
    }


    public static boolean check(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
