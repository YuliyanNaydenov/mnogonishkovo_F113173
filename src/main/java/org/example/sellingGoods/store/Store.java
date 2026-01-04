package org.example.sellingGoods.store;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Store {

    //unsorted
    // в нея влиза само Store thread-a, съответно е safe
   // private final Map<String, Integer> stock = new HashMap<>();
    private final Map<String, Integer> stock = new LinkedHashMap<>();

    public Store() {
        stock.put("Bread", 50);
        stock.put("Milk", 40);
        stock.put("Cheese", 30);
        stock.put("Meat", 25);
        stock.put("Apple", 60);
    }

    public synchronized boolean sellProduct(String productName, int quantity) {

        Integer available = stock.get(productName);

        if (available == null) {
            System.out.println(Thread.currentThread().getName()
                    + " -> Product not found: " + productName);
            return false;
        }

        if (available < quantity) {
            System.out.println(Thread.currentThread().getName()
                    + " -> Product out of stock" + productName
                    + " (requested: " + quantity + ", available: " + available + ")");
            return false;
        }

        stock.put(productName, available - quantity);

        System.out.println(Thread.currentThread().getName()
                + " -> Bought " + quantity + " " + productName);

        return true;
    }

    // Извеждане на крайните количества
    public void printStock() {
        System.out.println("\n=== FINAL STORE STOCK ===");
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
