import java.util.List;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        return sort(list);
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null || list.isEmpty()) return list;
        List<Integer> sortedList = sort(list);
        return sortedList.reversed();
    }
}
