// package ListSearchIndex;

import java.util.ArrayList;
import java.util.List;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null || list.isEmpty()) return null;
        Integer i = list.lastIndexOf(value);
        return i;
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list == null || list.isEmpty()) return null;
        System.out.println(list.indexOf(value));
        Integer i = list.indexOf(value);
        return i;
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> res = new ArrayList<>();
        if (list == null || list.isEmpty()) return res;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) {
                res.set(i, value);
            }
        }
        return res;
    }
}
