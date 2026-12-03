package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private ArrayList<OrderItem> items = new ArrayList<OrderItem>();

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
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

    public void clearOrder() {
        items.clear();
    }

    public String getReceipt(LocalDateTime currentDateTime) {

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

        StringBuilder sb = new StringBuilder();

        sb.append("====================================\n");
        sb.append("ORDER RECEIPT\n");
        sb.append("Date: ").append(formattedDate).append("\n");
        sb.append("====================================\n\n");

        sb.append("MILANESAS\n");
        sb.append("------------------------------------\n");

        if (!milanesas.isEmpty()) {
            sb.append(milanesas);
        } else {
            sb.append("  • None\n");
            sb.append("------------------------------------\n");
        }

        sb.append("\n");

        sb.append("DRINKS\n");
        sb.append("------------------------------------\n");

        if (!drinks.isEmpty()) {
            sb.append(drinks);
            sb.append("\nDrinks Total: $")
                    .append(drinksTotal)
                    .append("\n");
        } else {
            sb.append("  • None\n");
        }

        sb.append("------------------------------------\n\n");

        sb.append("SNACKS\n");
        sb.append("------------------------------------\n");

        if (!snacks.isEmpty()) {
            sb.append(snacks);
            sb.append("\nSnacks Total: $")
                    .append(snacksTotal)
                    .append("\n");
        } else {
            sb.append("  • None\n");
        }

        sb.append("------------------------------------\n\n");

        sb.append("====================================\n");
        sb.append("ORDER TOTAL: $")
                .append(getOrderTotal())
                .append("\n");
        sb.append("====================================\n");

        return sb.toString();
    }
}
