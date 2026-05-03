import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderAnalyzer {
    public static String getMostSoldProduct(List<Order> orders) {
        Map<String, Integer> totals = new HashMap<>();
        for (Order order : orders) {
            for (Item item : order.getItems()) {
                String name = item.getProduct().getName();
                totals.put(name, totals.getOrDefault(name, 0) + item.getQuantity());
            }
        }
        String best = null;
        int max = 0;
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }

    public static double getTotalValue(List<Order> orders) {
        double total = 0;
        for (Order order : orders) {
            total += order.getTotalPrice();
        }
        return total;
    }

    public static double getAverageValue(List<Order> orders) {
        if (orders.isEmpty()) return 0;
        return getTotalValue(orders) / orders.size();
    }
}
