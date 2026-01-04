package org.example.sellingGoods.task;

import org.example.sellingGoods.model.Basket;
import org.example.sellingGoods.store.Store;

import java.util.Map;

public class Customer implements Runnable {
    private final Store store;
    private final Basket basket;
    private final String name;

    public Customer(String name, Store store, Basket basket) {
        this.name = name;
        this.store = store;
        this.basket = basket;
    }

    @Override
    public void run() {
        Thread.currentThread().setName(name);

        System.out.println(name + " started shopping.");

        for (Map.Entry<String, Integer> entry : basket.getItems().entrySet()) {
            String product = entry.getKey();
            int quantity = entry.getValue();

            store.sellProduct(product, quantity);

            try {
                Thread.sleep(200); // sumulaciq za vremetraene na pokupka
            } catch (InterruptedException e) {
                System.out.println(name + " was interrupted.");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println(name + " finished shopping.");
    }
}
