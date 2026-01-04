package org.example.sellingGoods.model;

import java.util.HashMap;
import java.util.Map;

public class Basket {
    private final Map<String, Integer> items = new HashMap<>();

    // produkt v koshnica
    public void addProduct(String productName, int quantity) {
        items.put(productName, quantity);
    }

    // vrushta sustoqnie koshnica
    public Map<String, Integer> getItems() {
        return items;
    }
}
