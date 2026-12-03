package com.pluralsight;

import java.math.BigDecimal;

public class Drink implements OrderItem {
    private String drinkName;
    private int size;
    private int amount;

    public Drink(String drinkName, int size, int amount) {
        this.drinkName = drinkName;
        this.size = size;
        this.amount = amount;
    }

    public BigDecimal getIndividualPrice() {
        BigDecimal individualPrice = new BigDecimal("0.00");
        individualPrice = switch (size) {
            case 1 -> new BigDecimal("2.00");
            case 2 -> new BigDecimal("2.50");
            case 3 -> new BigDecimal("3.00");
            default -> individualPrice;
        };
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
        String sizeText = switch (size) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Unknown";
        };

        StringBuilder sb = new StringBuilder();

        sb.append("  • ")
                .append(drinkName)
                .append(" ")
                .append(sizeText)
                .append(" ($")
                .append(getIndividualPrice())
                .append(") x")
                .append(amount)
                .append("\n");

        return sb.toString();
    }

    @Override
    public String removePrint() {
        String sizeText = switch (size) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Unknown";
        };

        StringBuilder sb = new StringBuilder();

        sb.append(drinkName)
                .append(" ")
                .append(sizeText)
                .append(" ($")
                .append(getIndividualPrice())
                .append(") x")
                .append(amount);

        return sb.toString();
    }
}
