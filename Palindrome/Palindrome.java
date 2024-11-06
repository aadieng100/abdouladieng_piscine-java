public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s == null){return false;}
        String str = new StringBuilder(s).reverse().toString();
        return s.toLowerCase().equals(str.toLowerCase());
    }
}

