// package CleanExtract;

public class CleanExtract {
    public static String extract(String s) {
        String[] subStrings = s.split("\\|");
        StringBuilder res = new StringBuilder();
        for (String subString : subStrings) {
            String str = subString.trim();

            int start = str.indexOf('.');
            int end = str.lastIndexOf('.');

            if (start != -1 && end != -1 && start != end) {
                str = str.substring(start + 1, end).trim();
            }else if (start == 0) {
                str = str.substring(1).trim();
            }else if (end == str.length() - 1 && end != -1) {
                str = str.substring(0, end).trim();
            }else if (start != -1) {
                str = str.substring(start + 1).trim();
            }

            if (!str.isEmpty()) {
                if (res.length() > 0) {
                    res.append(" ");
                }
                res.append(str);
            }
        }
        return res.toString();
    }
}
