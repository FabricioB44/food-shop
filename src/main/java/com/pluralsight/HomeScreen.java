package com.pluralsight;

import java.time.LocalDateTime;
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

    private static final String[] regularToppings = {
            "Oregano",
            "Cilantro",
            "Parsley",
            "Gremolata",
            "Basil",
            "Thyme",
            "Rosemary",
            "Lettuce",
            "Lemon Juice"
    };

    private static final String[] sauces = {
            "Chimichurri",
            "Mayonnaise",
            "Ketchup",
            "Mustard",
            "Golf Sauce",
            "Tomato Sauce"
    };

    private static final String[] drinkFlavors = {
            "Manaos Cola",
            "Pritty Limon",
            "Paso de los Toros",
            "Crush Naranja"
    };

    private static final String[] snacks = {
            "French Fries",
            "Mashed Potatoes",
            "Salad"
    };

    Order order = new Order();

    public void display() {


        Scanner myScanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Welcome to the Food APP! What would you like to do?");
            System.out.println("1. New Order");
            System.out.println("0. Exit");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> newOrder(myScanner);
                case "0" -> {
                    myScanner.close();
                    running = false;
                }
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("Thank you for choosing us. Goodbye!");
    }

    public void newOrder(Scanner myScanner) {
        while (true) {
            System.out.println("What would you like to order?");
            System.out.println("1. Add Milanesa");
            System.out.println("2. Add Drink");
            System.out.println("3. Add Snack");
            System.out.println("4. Checkout");
            System.out.println("5. Remove Item");
            System.out.println("0. Cancel Order");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> addMilanesaMenu(myScanner);
                case "2" -> addSideMenu(myScanner, drinkFlavors, "Drink");
                case "3" -> addSideMenu(myScanner, snacks, "Snack");
                case "4" -> checkOutMenu(myScanner);
                case "5" -> removeItemMenu(myScanner);
                case "0" -> {
                    order.clearOrder();
                    System.out.println("Order cancelled.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void addMilanesaMenu(Scanner myScanner) {
        while (true) {
            System.out.println("What would you like to do?:");
            System.out.println("1. Build your own Milanesa");
            System.out.println("2. Choose signature Milanesa");
            System.out.println("0. Go Back");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    buildMilanesaMenu(myScanner);
                }
                case "2" -> {
                    addSignatureMilanesaMenu(myScanner);
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void addSignatureMilanesaMenu(Scanner myScanner) {
        int signatureMilanesaInput = 0;
        int milanesaSizeInput = 0;

        signatureMilanesaLoop:
        while (true) {
            System.out.println("Choose your signature Milanesa:");
            System.out.println("1. Napolitana");
            System.out.println("2. Al Caballo");
            System.out.println("3. A la Fugazzeta");
            System.out.println("4. Cheddar & Bacon");
            System.out.println("5. Sanguche de Milanesa");
            System.out.println("0. Discard Milanesa");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1","2","3","4","5" -> {
                    signatureMilanesaInput = Integer.parseInt(input);
                    break signatureMilanesaLoop;
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }

        milanesaSizeLoop:
        while (true) {
            System.out.println("Select size:");
            System.out.println("1. Small");
            System.out.println("2. Medium");
            System.out.println("3. Large");
            System.out.println("0. Discard Milanesa");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1","2","3" -> {
                    milanesaSizeInput = Integer.parseInt(input);
                    break milanesaSizeLoop;
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }

        Milanesa signatureMilanesa = null;

        switch (signatureMilanesaInput) {
            case 1 -> {
                signatureMilanesa = new MilanesaNapolitana(milanesaSizeInput);
            }
            case 2 -> {
                signatureMilanesa = new MilanesaAlCaballo(milanesaSizeInput);
            }
            case 3 -> {
                signatureMilanesa = new MilanesaALaFugazzeta(milanesaSizeInput);
            }
            case 4 -> {
                signatureMilanesa = new MilanesaCheddarAndBacon(milanesaSizeInput);
            }
            case 5 -> {
                signatureMilanesa = new SangucheDeMilanesa(milanesaSizeInput);
            }
            default -> System.out.println("Error occurred.");
        }

        addOnsOptionLoop:
        while (true) {
            System.out.println("Would you like to add any extra toppings?:");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println("0. Discard Milanesa");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    addOnMenu(myScanner, signatureMilanesa, milanesaSizeInput, premiumToppingsA, "PremiumA" );
                }
                case "2" -> {
                    order.addItem(signatureMilanesa);
                    System.out.println("Milanesa added to order.");
                    newOrder(myScanner);
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void buildMilanesaMenu(Scanner myScanner) {
        System.out.println("Select your Milanesa type:");
        System.out.println("1. Beef");
        System.out.println("2. Chicken");
        System.out.println("3. Lamb");
        System.out.println("4. Fillet");
        System.out.println("0. Discard Milanesa");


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
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }


        System.out.println("Select size:");
        System.out.println("1. Small");
        System.out.println("2. Medium");
        System.out.println("3. Large");
        System.out.println("0. Discard Milanesa");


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
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }

        System.out.println("Would you like it in a Sandwich?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.println("0. Discard Milanesa");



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
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }

        Milanesa milanesa = new Milanesa(milanesaTypeInput, milanesaSizeInput, milanesaSandwichInput);


        addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsA, "PremiumA" );
    }


    public void addOnMenu(Scanner myScanner, Milanesa milanesa, int milanesaSizeInput, String[] addOnList, String addOnType) {
        switch (addOnType) {
            case "PremiumA" -> {
                System.out.println("Select Premium Toppings:");
            }
            case "PremiumB" -> {
                System.out.println("Select Cheese Toppings:");
            }
            case "Regular" -> {
                System.out.println("Select Regular Toppings:");
            }
            case "Sauce" -> {
                System.out.println("Select Sauce:");
            }
        }


        for (int i = 0; i < addOnList.length; i++) {
            System.out.println((i + 1) + ". " + addOnList[i]);
        }

        System.out.println((addOnList.length + 1) + ". None");

        System.out.println("0. Discard Milanesa");

        String toppingInput = null;

        while (true) {
            String input = myScanner.nextLine().trim();

            try {
                int option = Integer.parseInt(input);

                if (option == 0) {
                    System.out.println("Milanesa discarded.");
                    return;
                }

                if (option >= 1 && option <= addOnList.length) {
                    toppingInput = addOnList[option - 1];
                    break;
                }

                if (option == addOnList.length + 1) {
                    switch (addOnType) {
                        case "PremiumA" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                            return;
                        }
                        case "PremiumB" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, regularToppings, "Regular");
                            return;
                        }
                        case "Regular" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, sauces, "Sauce");
                            return;
                        }
                        case "Sauce" -> {
                            order.addItem(milanesa);
                            System.out.println("Milanesa added to order.");
                            newOrder(myScanner);
                        }
                    }
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid option");
            }

            System.out.println("Invalid option");
        }

        boolean isThereExtraInput = false;


        if (addOnType.equals("PremiumA") || addOnType.equals("PremiumB")) {
            System.out.println("Extra:");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.println("0. Discard Milanesa");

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
                        System.out.println("Milanesa discarded.");
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }
            }
        }

        switch (addOnType) {
            case "PremiumA" -> {
                milanesa.newAddOn(new PremiumA(toppingInput, isThereExtraInput, milanesaSizeInput));
                System.out.println("Would you like to add another premium topping?");
            }
            case "PremiumB" -> {
                milanesa.newAddOn(new PremiumB(toppingInput, isThereExtraInput, milanesaSizeInput));
                System.out.println("Would you like to add another cheese topping?");
            }
            case "Regular" -> {
                milanesa.newAddOn(new RegularTopping(toppingInput));
                System.out.println("Would you like to add another spice topping?");
            }
            case "Sauce" -> {
                milanesa.newAddOn(new Sauce(toppingInput));
                System.out.println("Would you like to add another sauce?");
            }
        }

        System.out.println("1. Yes");
        System.out.println("2. No");
        System.out.println("0. Discard Milanesa");


        addAnotherLoop:
        while (true) {
            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    switch (addOnType) {
                        case "PremiumA" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsA, "PremiumA");
                        }
                        case "PremiumB" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                        }
                        case "Regular" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, regularToppings, "Regular");
                        }
                        case "Sauce" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, sauces, "Sauce");
                        }
                    }
                }
                case "2" -> {
                    switch (addOnType) {
                        case "PremiumA" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsB, "PremiumB");
                        }
                        case "PremiumB" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, regularToppings, "Regular");
                        }
                        case "Regular" -> {
                            addOnMenu(myScanner, milanesa, milanesaSizeInput, sauces, "Sauce");
                        }
                        case "Sauce" -> {
                            break addAnotherLoop;
                        }
                    }
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }

        order.addItem(milanesa);
        System.out.println("Milanesa added to order.");
        newOrder(myScanner);
    }

    public void addSideMenu(Scanner myScanner, String[] extraList, String extraType) {

        int sizeInput = 0;

        if (extraType.equals("Drink")) {
            System.out.println("Select Drink Size:");
            System.out.println("1. Small");
            System.out.println("2. Medium");
            System.out.println("3. Large");
            System.out.println("0. Discard Drink");

            while (true) {
                String input = myScanner.nextLine().trim();

                switch (input) {
                    case "1" -> {
                        sizeInput = 1;
                    }
                    case "2" -> {
                        sizeInput = 2;
                    }
                    case "3" -> {
                        sizeInput = 3;
                    }
                    case "0" -> {
                        System.out.println("Drink discarded.");
                        return;
                    }
                    default -> {
                        System.out.println("Invalid option");
                        continue;
                    }
                }
                break;
            }
        }

        switch (extraType) {
            case "Drink" -> {
                System.out.println("Select Drink Flavor:");
            }
            case "Snack" -> {
                System.out.println("Select Your Snack:");
            }
        }

        for (int i = 0; i < extraList.length; i++) {
            System.out.println((i + 1) + ". " + extraList[i]);
        }

        switch (extraType) {
            case "Drink" -> {
                System.out.println("0. Discard Drink");
            }
            case "Snack" -> {
                System.out.println("0. Discard Snack");
            }
        }

        String userChoiceInput = null;

        while (true) {
            String input = myScanner.nextLine().trim();

            try {
                int option = Integer.parseInt(input);

                if (option == 0) {
                    switch (extraType) {
                        case "Drink" -> {
                            System.out.println("Drink discarded.");
                        }
                        case "Snack" -> {
                            System.out.println("Snack discarded.");
                        }
                    }
                    return;
                }

                if (option >= 1 && option <= extraList.length) {
                    userChoiceInput = extraList[option - 1];
                    break;
                }

            } catch (NumberFormatException e) {
                // ignore
            }

            System.out.println("Invalid option");
        }

        System.out.print("Select amount: ");
        int amountInput;

        while (true) {
            String input = myScanner.nextLine().trim();

            try {
                amountInput = Integer.parseInt(input);

                if (amountInput > 0) {
                    break;
                }

                switch (extraType) {
                    case "Drink" -> {
                        System.out.println("Drink discarded.");
                    }
                    case "Snack" -> {
                        System.out.println("Snack discarded.");
                    }
                }
                return;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        }

        switch (extraType) {
            case "Drink" -> {
                Drink drink = new Drink(userChoiceInput, sizeInput, amountInput);
                drink.print();
                order.addItem(drink);
                System.out.println("Drink added to order.");
                newOrder(myScanner);
            }
            case "Snack" -> {
                Snack snack = new Snack(userChoiceInput, amountInput);
                snack.print();
                order.addItem(snack);
                System.out.println("Snack added to order.");
                newOrder(myScanner);
            }
        }
    }


    public void checkOutMenu(Scanner myScanner) {
        if (order.isEmpty()) {
            System.out.println("An empty order cannot be checked out!");
            return;
        }

        LocalDateTime receiptTime = LocalDateTime.now();

        System.out.println(order.getReceipt(receiptTime));

        while (true) {
            System.out.println("Would you like to confirm your purchase?");
            System.out.println("1. Confirm");
            System.out.println("2. Go Back");
            System.out.println("0. Cancel Order");

            String input = myScanner.nextLine().trim();

            switch (input.toUpperCase()) {
                case "1" -> {
                    System.out.println("Purchase confirmed. Thank you for shopping with us!");
                    ReceiptFileManager.saveReceipt(order, receiptTime);
                    order.clearOrder();
                    return;
                }
                case "2" -> {
                    return;
                }
                case "0" -> {
                    order.clearOrder();
                    System.out.println("Order cancelled.");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void removeItemMenu(Scanner myScanner) {
        if (order.isEmpty()) {
            System.out.println("Order is already empty!");
            return;
        }

        System.out.println("Select an item to remove:");
        for (int i = 0; i < order.getItems().size(); i++) {
            OrderItem item = order.getItems().get(i);
            System.out.println((i + 1) + ". " + item.removePrint());
        }
        System.out.println("0. Go Back");

        while (true) {
            String input = myScanner.nextLine().trim();
            try {
                int option = Integer.parseInt(input);

                if (option == 0) {
                    return;
                }

                if (option >= 1 && option <= order.getItems().size()) {
                    OrderItem removed = order.getItems().get(option - 1);

                    order.removeItem(option - 1);

                    System.out.println(removed.removePrint() + " removed.");
                    return;
                }

            }
            catch (NumberFormatException e) {
                System.out.println("Invalid option");
            }
            System.out.println("Invalid option");
        }
    }
}
