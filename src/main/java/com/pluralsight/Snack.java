package com.pluralsight;

import java.math.BigDecimal;

public class Snack implements OrderItem {
    private String snackName;
    private int amount;

    public Snack(String snackName, int amount) {
        this.snackName = snackName;
        this.amount = amount;
    }

    public BigDecimal getIndividualPrice() {
        BigDecimal individualPrice = new BigDecimal("1.50");
        return individualPrice;
    }

    public BigDecimal getPrice() {
        BigDecimal price = getIndividualPrice();
        price = price.multiply(BigDecimal.valueOf(amount));
        price = price.setScale(2, BigDecimal.ROUND_HALF_UP);
        return price;
    }

    @Override
    public String print() {
        StringBuilder sb = new StringBuilder();

        sb.append("  • ")
                .append(snackName)
                .append(" ($")
                .append(getIndividualPrice())
                .append(") x")
                .append(amount)
                .append("\n");

        return sb.toString();
    }

    @Override
    public String removePrint() {
        StringBuilder sb = new StringBuilder();

        sb.append(snackName)
                .append(" ($")
                .append(getIndividualPrice())
                .append(") x")
                .append(amount);

        return sb.toString();
    }
}
