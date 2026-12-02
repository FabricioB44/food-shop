package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private ArrayList<OrderItem> items = new ArrayList<OrderItem>();

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public BigDecimal getOrderTotal() {
        BigDecimal total = new BigDecimal(0);
        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void cancelOrder() {
        items.clear();
    }

    public void print() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formattedDate = now.format(formatter);

        StringBuilder milanesas = new StringBuilder();
        StringBuilder drinks = new StringBuilder();
        StringBuilder snacks = new StringBuilder();

        BigDecimal drinksTotal = BigDecimal.ZERO;
        BigDecimal snacksTotal = BigDecimal.ZERO;

        for (OrderItem item : items) {

            if (item instanceof Milanesa) {
                milanesas.append(item.print());
            }

            else if (item instanceof Drink) {
                drinks.append(item.print());
                drinksTotal = drinksTotal.add(item.getPrice());
            }

            else if (item instanceof Snack) {
                snacks.append(item.print());
                snacksTotal = snacksTotal.add(item.getPrice());
            }
        }

        System.out.println("====================================");
        System.out.println("ORDER RECEIPT");
        System.out.println("Date: " + formattedDate);
        System.out.println("====================================");
        System.out.println();



        System.out.println("MILANESAS");
        System.out.println("------------------------------------");
        if (!milanesas.isEmpty()) {
            System.out.println(milanesas);
        } else {
            System.out.println("  • None");
            System.out.println("------------------------------------\n");
        }



        System.out.println("DRINKS");
        System.out.println("------------------------------------");

        if (!drinks.isEmpty()) {
            System.out.println(drinks);
            System.out.println("Drinks Total: $" + drinksTotal);
        } else {
            System.out.println("  • None");
        }

        System.out.println("------------------------------------");
        System.out.println();


        System.out.println("SNACKS");
        System.out.println("------------------------------------");

        if (!snacks.isEmpty()) {
            System.out.println(snacks);
            System.out.println("Snacks Total: $" + snacksTotal);
        } else {
            System.out.println("  • None");
        }

        System.out.println("------------------------------------");
        System.out.println();

        System.out.println("====================================");
        System.out.println(
                "ORDER TOTAL: $" + getOrderTotal());

        System.out.println("====================================");
    }
}
