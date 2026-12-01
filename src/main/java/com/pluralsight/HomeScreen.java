package com.pluralsight;

import java.util.Scanner;

public class HomeScreen {
    private static final String[] premiumToppingsA = {
            "Fried Egg",
            "Bacon",
            "Ham",
            "Eggplant",
            "Tomatoes",
            "Onions"
    };

    private static final String[] premiumToppingsB = {
            "Mozzarella",
            "Parmesan",
            "Cheddar",
            "Provolone"
    };

    public void display() {
        System.out.println("Welcome to the Food APP! What would you like to do?");
        System.out.println("1. New Order");
        System.out.println("0. Exit");

        Scanner myScanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> newOrder(myScanner);
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("Thank you for choosing us. Goodbye!");
    }

    public void newOrder(Scanner myScanner) {
        System.out.println("What would you like to order?");
        System.out.println("1. Add Milanesa");
        System.out.println("2. Add Drink");
        System.out.println("3. Add Snack");
        System.out.println("4. Checkout");
        System.out.println("0. Cancel Order");

        boolean running = true;

        while (running) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> addMilanesaMenu(myScanner);
//                case "2" -> addDrinkMenu();
//                case "3" -> addSnackMenu();
//                case "4" -> checkOutMenu();
                case "0" -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void addMilanesaMenu(Scanner myScanner) {
        System.out.println("Select your Milanesa type:");
        System.out.println("1. Beef");
        System.out.println("2. Chicken");
        System.out.println("3. Lamb");
        System.out.println("4. Fillet");
        System.out.println("0. Cancel Order");


        String milanesaTypeInput = "";

        milanesaTypeLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    milanesaTypeInput = "Beef";
                    break milanesaTypeLoop;
                }
                case "2" -> {
                    milanesaTypeInput = "Chicken";
                    break milanesaTypeLoop;
                }
                case "3" -> {
                    milanesaTypeInput = "Lamb";
                    break milanesaTypeLoop;
                }
                case "4" -> {
                    milanesaTypeInput = "Fillet";
                    break milanesaTypeLoop;
                }
                case "0" -> {
                    break milanesaTypeLoop;
                }
                default -> System.out.println("Invalid option");
            }
        }


        System.out.println("Select size:");
        System.out.println("1. Small");
        System.out.println("2. Medium");
        System.out.println("3. Large");
        System.out.println("0. Cancel Order");


        int milanesaSizeInput = 0;

        milanesaSizeLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    milanesaSizeInput = 1;
                    break milanesaSizeLoop;
                }
                case "2" -> {
                    milanesaSizeInput = 2;
                    break milanesaSizeLoop;
                }
                case "3" -> {
                    milanesaSizeInput = 3;
                    break milanesaSizeLoop;
                }
                case "0" -> {
                    break milanesaSizeLoop;
                }
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("Would you like it in a Sandwich?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.println("0. Cancel Order");



        boolean milanesaSandwichInput = false;

        milanesaSandwichLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    milanesaSandwichInput = true;
                    break milanesaSandwichLoop;
                }
                case "2" -> {
                    break milanesaSandwichLoop;
                }
                case "0" -> {
                    break milanesaSandwichLoop;
                }
                default -> System.out.println("Invalid option");
            }
        }

        Milanesa milanesa = new Milanesa(milanesaTypeInput, milanesaSizeInput, milanesaSandwichInput);

        addPremiumToppingMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsA, "PremiumA" );
    }


    public void addPremiumToppingMenu(Scanner myScanner, Milanesa milanesa, int milanesaSizeInput, String[] toppingOptions, String toppingGroup) {
        switch (toppingGroup) {
            case "PremiumA" -> {
                System.out.println("Select Premium Topping:");
            }
            case "PremiumB" -> {
                System.out.println("Select Cheese Topping:");
            }
        }


        for (int i = 0; i < toppingOptions.length; i++) {
            System.out.println((i + 1) + ". " + toppingOptions[i]);
        }

        System.out.println((toppingOptions.length + 1) + ". None");

        System.out.println("0. Cancel Order");

        String toppingInput = null;

        while (true) {
            String input = myScanner.nextLine().trim();

            try {
                int option = Integer.parseInt(input);

                if (option == 0) {
                    return;
                }

                if (option >= 1 && option <= toppingOptions.length) {
                    toppingInput = toppingOptions[option - 1];
                    break;
                }

                if (option == toppingOptions.length + 1) {
                    addPremiumToppingMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid option");
            }

            System.out.println("Invalid option");
        }


        System.out.println("Extra:");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.println("0. Cancel Order");


        boolean isThereExtraInput = false;

        isThereExtraLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    isThereExtraInput = true;
                    break isThereExtraLoop;
                }
                case "2" -> {
                    break isThereExtraLoop;
                }
                case "0" -> {
                    break isThereExtraLoop;
                }
                default -> System.out.println("Invalid option");
            }
        }

        switch (toppingGroup) {
            case "PremiumA" -> {
                milanesa.newAddOn(new PremiumA(toppingInput, isThereExtraInput, milanesaSizeInput));
            }
            case "PremiumB" -> {
                milanesa.newAddOn(new PremiumB(toppingInput, isThereExtraInput, milanesaSizeInput));
            }
        }

        switch (toppingGroup) {
            case "PremiumA" -> {
                System.out.println("Would you like to add another premium topping?");
            }
            case "PremiumB" -> {
                System.out.println("Would you like to add another cheese topping?");
            }
        }
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.println("0. Cancel Order");



        addAnotherLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    switch (toppingGroup) {
                        case "PremiumA" -> {
                            addPremiumToppingMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsA, "PremiumA");
                        }
                        case "PremiumB" -> {
                            addPremiumToppingMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                        }
                    }
                }
                case "2" -> {
                    switch (toppingGroup) {
                        case "PremiumA" -> {
                            addPremiumToppingMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                        }
                        case "PremiumB" -> {
                            break addAnotherLoop;
                        }
                    }
                }
                case "0" -> {
                    break addAnotherLoop;
                }
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("test");
        milanesa.print();
    }
}
