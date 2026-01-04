package org.example;

import org.example.sellingGoods.model.Basket;
import org.example.sellingGoods.store.Store;
import org.example.sellingGoods.task.Customer;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        // shared resource
        Store store = new Store();

        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Random basket /1
        Random random = new Random();

        // kopuvachi
        for (int i = 1; i <= 10; i++) {

            // Random basket /2

            Basket basket = new Basket();

            int breadQty  = random.nextInt(3); // 0–2
            int milkQty   = random.nextInt(3); // 0–2
            int appleQty  = random.nextInt(5); // 0–4
            int cheeseQty = random.nextInt(3); // 0–2

            if (breadQty > 0) {
                basket.addProduct("Bread", breadQty);
            }
            if (milkQty > 0) {
                basket.addProduct("Milk", milkQty);
            }
            if (appleQty > 0) {
                basket.addProduct("Apple", appleQty);
            }
            if (cheeseQty > 0) {
                basket.addProduct("Cheese", cheeseQty);
            }

            Customer customer = new Customer(
                    "Customer-" + i,
                    store,
                    basket
            );

            //hardcoded basket

//            Basket basket = new Basket();
//
//            // Примерно съдържание на кошницата
//            basket.addProduct("Bread", 2);
//            basket.addProduct("Milk", 1);
//            basket.addProduct("Apple", 3);
//            basket.addProduct("Cheese", 2);
//
//            Customer customer = new Customer(
//                    "Customer-" + i,
//                    store,
//                    basket
//            );

            executor.execute(customer);
        }


        executor.shutdown();

        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }

        store.printStock();

    }
}