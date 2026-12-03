package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Milanesa implements OrderItem {
    private String milanesaType;
    private int size;
    private ArrayList<AddOn> addOns = new ArrayList<>();
    private boolean isSandwich;

    Milanesa(String milanesaType, int size, boolean isSandwich) {
        this.milanesaType = milanesaType;
        this.size = size;
        this.isSandwich = isSandwich;
    }

    public void newAddOn(AddOn addOn) {
        addOns.add(addOn);
    }

    public String getMilanesaType() {
        return milanesaType;
    }

    public int getSize() {
        return size;
    }

    public ArrayList<AddOn> getAddOns() {
        return addOns;
    }

    public boolean isSandwich() {
        return isSandwich;
    }

    public BigDecimal getIndividualPrice() {
        BigDecimal individualPrice = switch (size) {
            case 1 -> new BigDecimal("3.50");
            case 2 -> new BigDecimal("7.50");
            case 3 -> new BigDecimal("9.50");
            default -> new BigDecimal("0.00");
        };
        individualPrice = individualPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
        return individualPrice;
    }

    public BigDecimal getPrice() {
        BigDecimal totalPrice = getIndividualPrice();
        for (AddOn addOn : addOns) {
            totalPrice = totalPrice.add(addOn.getPrice());
        }
        totalPrice = totalPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
        return totalPrice;
    }

    @Override
    public String print() {
        StringBuilder premiumA = new StringBuilder();
        StringBuilder premiumB = new StringBuilder();
        StringBuilder regular = new StringBuilder();
        StringBuilder sauces = new StringBuilder();

        for (AddOn addOn : addOns) {
            if (addOn instanceof PremiumA premiumAItem) {
                premiumA.append(premiumAItem.print());
            }

            else if (addOn instanceof PremiumB premiumBItem) {
                premiumB.append(premiumBItem.print());
            }

            else if (addOn instanceof RegularTopping regularItem) {
                regular.append(regularItem.print());
            }

            else if (addOn instanceof Sauce sauceItem) {
                sauces.append(sauceItem.print());
            }
        }

        String sizeText = switch (size) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Unknown";
        };

        StringBuilder sb = new StringBuilder();
        sb.append(milanesaType).append(" Milanesa\n");
        sb.append("  • Size: ")
                .append(sizeText)
                .append(" ($")
                .append(getIndividualPrice())
                .append(")\n");

        sb.append("Premium Toppings:\n");
        sb.append(premiumA.isEmpty() ? "  • None\n" : premiumA);

        sb.append("Cheese Toppings:\n");
        sb.append(premiumB.isEmpty() ? "  • None\n" : premiumB);

        sb.append("Spice Toppings:\n");
        sb.append(regular.isEmpty() ? "  • None\n" : regular);

        sb.append("Sauces:\n");
        sb.append(sauces.isEmpty() ? "  • None\n" : sauces);

        sb.append("Sandwich: " + (isSandwich ? "\n  • Yes" : "\n  • No") + "\n");

        sb.append("\nMilanesa Total: $")
                .append(getPrice())
                .append("\n");
        sb.append("------------------------------------\n");
        return sb.toString();
    }

    @Override
    public String removePrint() {
        StringBuilder sb = new StringBuilder();

        String sizeText = switch (size) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Unknown";
        };

        sb.append(milanesaType).append(" Milanesa ")
                .append(sizeText)
                .append(" ($")
                .append(getIndividualPrice())
                .append(")");

        return sb.toString();
    }
}
