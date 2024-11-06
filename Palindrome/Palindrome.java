public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null){return false;}
        s = s.toLowerCase();
        String str = new StringBuilder(s).reverse().toString();
        return s.equals(str.toLowerCase());
    }
}

