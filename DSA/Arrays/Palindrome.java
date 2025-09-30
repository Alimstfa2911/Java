public class Palindrome {

    // Approach -1 two pointers

    public static boolean checkPalindrome(String str) {
        int left = 0, right = str.length() - 1;

        while(left < right) {
            if(str.charAt(left) != str.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    // Approach - 2 Reverse String
    
    public static boolean checkPalindromeReverseString(String str) {
        return str.equals(new StringBuilder(str).reverse().toString());
    }

    public static void main(String args[]) {
        String str = " madam ";

        System.out.println("Check Palindrome : " + checkPalindromeReverseString(str));
    }
}