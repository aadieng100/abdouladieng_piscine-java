import java.util.ArrayList;
import java.util.List;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list.isEmpty()) return null;
        return list.size()-1;
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list.isEmpty()) return null;
        return 0;
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        if (list.isEmpty()) return null;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            res.set(i, i);
        }
        return res;
    }
}
