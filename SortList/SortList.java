import java.util.List;
import java.util.Collections;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        if (list == null || list.isEmpty()) return list;
        Collections.sort(list);
        return list;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null || list.isEmpty()) return list;
        Collections.sort(list);
        Collections.reverse(list);
        return list;
    }
}
