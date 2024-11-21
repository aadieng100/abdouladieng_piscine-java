import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        if (inventory == null || inventory.isEmpty() || productId == null || !inventory.containsKey(productId)) return -1;
        return inventory.get(productId);
    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        List<String> list = new ArrayList<>(); 
        if (inventory == null || inventory.isEmpty()) return list;
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            if (entry.getValue().equals(price)) list.add(entry.getKey());
        }
        return list;
    }
}
