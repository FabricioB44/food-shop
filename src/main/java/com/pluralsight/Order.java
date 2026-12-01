package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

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

    public void cancelOrder(ArrayList<OrderItem> items) {
        items.clear();
    }

    public void print() {
        for (OrderItem item : items) {
            item.print();
        }
        System.out.println("Total Order Price: " + getOrderTotal());
    }
}
