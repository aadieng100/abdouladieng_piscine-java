public class StringReplace {
    public static String replace(String s, Object target, Object replacement) {
        String t = target + "";
        String r = replacement + "";
        return s != null ? s.replace(t, r) : null;
    }
}
