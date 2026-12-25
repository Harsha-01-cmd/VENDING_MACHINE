package vendingmachine.entity;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, Item> itemMap = new HashMap<>();
    private final Map<String, Integer> stockMap = new HashMap<>();

    public void addItem(String code, Item item, int quantity) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Item code must not be blank");
        }
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Initial quantity must not be negative");
        }
        itemMap.put(code, item);
        stockMap.put(code, quantity);
    }

    public Item getItem(String code) {
        return itemMap.get(code);
    }

    public boolean isAvailable(String code) {
        return stockMap.getOrDefault(code, 0) > 0;
    }

    public void reduceStock(String code) {
        if (!isAvailable(code)) {
            throw new IllegalStateException("Item is not available: " + code);
        }
        stockMap.put(code, stockMap.get(code) - 1);
    }

    public int getStock(String code) {
        return stockMap.getOrDefault(code, 0);
    }

    public void restock(String code, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Restock quantity must not be negative");
        }
        if (!itemMap.containsKey(code)) {
            throw new IllegalArgumentException("Unknown item code: " + code);
        }
        stockMap.put(code, getStock(code) + quantity);
    }
}