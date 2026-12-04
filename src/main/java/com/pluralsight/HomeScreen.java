package com.pluralsight;

import java.time.LocalDateTime;
import java.util.Scanner;

public class HomeScreen {
    String[] milanesaTypes = {
            "Beef \uD83D\uDC04",
            "Chicken \uD83D\uDC14",
            "Lamb \uD83D\uDC11",
            "Fillet \uD83D\uDC1F"
    };

    private static final String[] premiumToppingsA = {
            "Fried Egg \uD83C\uDF73",
            "Bacon \uD83E\uDD53",
            "Ham \uD83D\uDC16",
            "Eggplant \uD83C\uDF46",
            "Tomatoes \uD83C\uDF45",
            "Onions \uD83E\uDDC5"
    };

    private static final String[] premiumToppingsB = {
            "Mozzarella \uD83E\uDDC0",
            "Parmesan \uD83E\uDDC0",
            "Cheddar \uD83E\uDDC0",
            "Provolone \uD83E\uDDC0"
    };

    private static final String[] regularToppings = {
            "Oregano \uD83C\uDF43",
            "Cilantro \uD83C\uDF43",
            "Parsley \uD83C\uDF43",
            "Gremolata \uD83C\uDF43",
            "Basil \uD83C\uDF43",
            "Thyme \uD83C\uDF43",
            "Rosemary \uD83C\uDF43",
            "Lettuce \uD83E\uDD6C",
            "Lemon Juice \uD83C\uDF4B"
    };

    private static final String[] sauces = {
            "Chimichurri \uD83C\uDF36\uFE0F",
            "Mayonnaise ⬜",
            "Ketchup \uD83D\uDFE5",
            "Mustard \uD83D\uDFE8",
            "Golf Sauce \uD83D\uDFE7",
            "Tomato Sauce \uD83E\uDD6B"
    };

    private static final String[] drinkFlavors = {
            "Manaos Cola \uD83E\uDD64",
            "Pritty Limon \uD83C\uDF4B",
            "Paso de los Toros \uD83D\uDC02",
            "Crush Naranja \uD83C\uDF4A"
    };

    private static final String[] snacks = {
            "French Fries \uD83C\uDF5F",
            "Mashed Potatoes \uD83E\uDD54 \uD83E\uDD77",
            "Salad \uD83E\uDD57"
    };

    Order order = new Order();

    public void display() {
        Scanner myScanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to the Millonesa Food APP! What would you like to do?");
            System.out.println("1. New Order ➕");
            System.out.println("0. Exit \uD83D\uDC4B");

            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1" -> newOrder(myScanner);
                case "0" -> {
                    myScanner.close();
                    System.out.println("\nThank you for choosing Millonesa. Goodbye!");
                    return;
                }
                default -> System.out.println("\nInvalid option");
            }
        }
    }

    public void newOrder(Scanner myScanner) {
        while (true) {
            System.out.println("\nWhat would you like to order?");
            System.out.println("1. Add Milanesa \uD83D\uDE0B");
            System.out.println("2. Add Drink \uD83E\uDDC9");
            System.out.println("3. Add Snack \uD83C\uDF5F");
            System.out.println("4. Checkout \uD83E\uDDFE");
            System.out.println("5. Remove Item \uD83D\uDDD1\uFE0F");
            System.out.println("0. Cancel Order ❌");

            String input = myScanner.nextLine().trim();

            switch (input) {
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
                default -> System.out.println("\nInvalid option");
            }
        }
    }

    public void addMilanesaMenu(Scanner myScanner) {
        while (true) {
            System.out.println("\nWhat would you like to do?:");
            System.out.println("1. Build your own Milanesa \uD83D\uDEE0\uFE0F");
            System.out.println("2. Choose signature Milanesa \uD83D\uDC4C");
            System.out.println("0. Go Back ↩\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1" -> buildMilanesaMenu(myScanner);
                case "2" -> addSignatureMilanesaMenu(myScanner);
                case "0" -> { return; }
                default -> System.out.println("\nInvalid option");
            }
        }
    }

    public void addSignatureMilanesaMenu(Scanner myScanner) {
        int signatureMilanesaInput = 0;
        int milanesaSizeInput = 0;

        signatureMilanesaLoop:
        while (true) {
            System.out.println("\nChoose your signature Milanesa:");
            System.out.println("1. Napolitana \uD83C\uDF45");
            System.out.println("2. Al Caballo \uD83D\uDC34");
            System.out.println("3. A la Fugazzeta \uD83C\uDF55");
            System.out.println("4. Cheddar & Bacon \uD83E\uDD53");
            System.out.println("5. Sanguche de Milanesa \uD83E\uDD6A");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1","2","3","4","5" -> {
                    signatureMilanesaInput = Integer.parseInt(input);
                    break signatureMilanesaLoop;
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("\nInvalid option");
            }
        }

        milanesaSizeLoop:
        while (true) {
            System.out.println("\nSelect size:");
            System.out.println("1. Small \uD83E\uDD77");
            System.out.println("2. Medium ◽");
            System.out.println("3. Large ⬜");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1","2","3" -> {
                    milanesaSizeInput = Integer.parseInt(input);
                    break milanesaSizeLoop;
                }
                case "0" -> {
                    System.out.println("Milanesa discarded.");
                    return;
                }
                default -> System.out.println("\nInvalid option");
            }
        }

        Milanesa signatureMilanesa = switch (signatureMilanesaInput) {
            case 1 -> new MilanesaNapolitana(milanesaSizeInput);
            case 2 -> new MilanesaAlCaballo(milanesaSizeInput);
            case 3 -> new MilanesaALaFugazzeta(milanesaSizeInput);
            case 4 -> new MilanesaCheddarAndBacon(milanesaSizeInput);
            case 5 -> new SangucheDeMilanesa(milanesaSizeInput);
            default -> null;
        };

        addOnsOptionLoop:
        while (true) {
            System.out.println("\nWould you like to add any extra toppings?:");
            System.out.println("1. Yes \uD83D\uDC4D");
            System.out.println("2. No \uD83D\uDC4E");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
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
                default -> System.out.println("\nInvalid option");
            }
        }
    }

    public void buildMilanesaMenu(Scanner myScanner) {
        String milanesaTypeInput = "";

        while (true) {
            System.out.println("\nSelect your Milanesa type:");
            for (int i = 0; i < milanesaTypes.length; i++) {
                System.out.println((i + 1) + ". " + milanesaTypes[i]);
            }
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            try {
                int option = Integer.parseInt(input);

                if (option >= 1 && option <= milanesaTypes.length) {
                    milanesaTypeInput = milanesaTypes[option - 1];
                    break;
                } else if (option == 0) {
                    System.out.println("Milanesa discarded.");
                    return;
                } else {
                    System.out.println("\nInvalid option");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid option");
            }
        }

        int milanesaSizeInput = 0;

        while (true) {
            System.out.println("\nSelect size:");
            System.out.println("1. Small \uFE0F");
            System.out.println("2. Medium ◽");
            System.out.println("3. Large ⬜");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            if(input.matches("[123]")){
                milanesaSizeInput = Integer.parseInt(input);
                break;
            } else if (input.equals("0")) {
                System.out.println("Milanesa discarded.");
                return;
            } else {
                System.out.println("\nInvalid option");
            }
        }

        boolean milanesaSandwichInput = false;

        milanesaSandwichLoop:
        while (true) {
            System.out.println("\nWould you like it in a Sandwich?");
            System.out.println("1. Yes \uD83D\uDC4D");
            System.out.println("2. No \uD83D\uDC4E");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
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
                default -> System.out.println("\nInvalid option");
            }
        }

        Milanesa milanesa = new Milanesa(milanesaTypeInput, milanesaSizeInput, milanesaSandwichInput);

        addOnMenu(myScanner, milanesa, milanesaSizeInput, premiumToppingsA, "PremiumA" );
    }


    public void addOnMenu(Scanner myScanner, Milanesa milanesa, int milanesaSizeInput, String[] addOnList, String addOnType) {
        String toppingInput = null;

        while (true) {
            switch (addOnType) {
                case "PremiumA" -> System.out.println("\nSelect Premium Toppings:");
                case "PremiumB" -> System.out.println("\nSelect Cheese Toppings:");
                case "Regular" -> System.out.println("\nSelect Regular Toppings:");
                case "Sauce" -> System.out.println("\nSelect Sauce:");
            }

            for (int i = 0; i < addOnList.length; i++) {
                System.out.println((i + 1) + ". " + addOnList[i]);
            }

            System.out.println((addOnList.length + 1) + ". None \uD83D\uDE45");

            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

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
                System.out.println("\nInvalid option");
            }
        }

        boolean isThereExtraInput = false;


        if (addOnType.equals("PremiumA") || addOnType.equals("PremiumB")) {

            isThereExtraLoop:
            while (true) {
                System.out.println("Extra:");
                System.out.println("1. Yes \uD83D\uDC4D");
                System.out.println("2. No \uD83D\uDC4E");
                System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

                String input = myScanner.nextLine().trim();

                switch (input) {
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
                    default -> System.out.println("\nInvalid option");
                }
            }
        }

        String toppingTitle = "";

        switch (addOnType) {
            case "PremiumA" -> {
                milanesa.newAddOn(new PremiumA(toppingInput, isThereExtraInput, milanesaSizeInput));
                toppingTitle = "premium topping";
            }
            case "PremiumB" -> {
                milanesa.newAddOn(new PremiumB(toppingInput, isThereExtraInput, milanesaSizeInput));
                toppingTitle = "cheese topping";
            }
            case "Regular" -> {
                milanesa.newAddOn(new RegularTopping(toppingInput));
                toppingTitle = "spice topping";
            }
            case "Sauce" -> {
                milanesa.newAddOn(new Sauce(toppingInput));
                toppingTitle = "sauce";
            }
        }




        addAnotherLoop:
        while (true) {
            System.out.println("\nWould you like to add another " + toppingTitle + "?");
            System.out.println("1. Yes \uD83D\uDC4D");
            System.out.println("2. No \uD83D\uDC4E");
            System.out.println("0. Discard Milanesa \uD83D\uDDD1\uFE0F");

            String input = myScanner.nextLine().trim();

            switch (input) {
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
                default -> System.out.println("\nInvalid option");
            }
        }

        order.addItem(milanesa);
        System.out.println("Milanesa added to order.");
        newOrder(myScanner);
    }

    public void addSideMenu(Scanner myScanner, String[] extraList, String extraType) {
        int sizeInput = 0;

        if (extraType.equals("Drink")) {
            while (true) {
                System.out.println("\nSelect Drink Size:");
                System.out.println("1. Small \uFE0F");
                System.out.println("2. Medium ◽");
                System.out.println("3. Large ⬜");
                System.out.println("0. Discard Drink \uD83D\uDDD1\uFE0F");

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
                        System.out.println("\nInvalid option");
                        continue;
                    }
                }
                break;
            }
        }

        String userChoiceInput = null;

        while (true) {
            System.out.println(extraType.equals("Drink") ? "\nSelect Drink Flavor:" : "\nSelect Your Snack:");

            for (int i = 0; i < extraList.length; i++) {
                System.out.println((i + 1) + ". " + extraList[i]);
            }

            System.out.println(extraType.equals("Drink") ? "0. Discard Drink \uD83D\uDDD1\uFE0F" : "0. Discard Snack \uD83D\uDDD1\uFE0F");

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
                //
            }

            System.out.println("\nInvalid option");
        }

        System.out.print("\nSelect amount: ");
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
                System.out.println("\nInvalid option");
            }
        }

        switch (extraType) {
            case "Drink" -> {
                order.addItem(new Drink(userChoiceInput, sizeInput, amountInput));
                System.out.println(amountInput > 1 ? "Drinks added to order." : "Drink added to order.");
                newOrder(myScanner);
            }
            case "Snack" -> {
                order.addItem(new Snack(userChoiceInput, amountInput));
                System.out.println(amountInput > 1 ? "Snacks added to order." : "Snack added to order.");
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

        System.out.println();
        System.out.println(order.getReceipt(receiptTime));

        while (true) {
            System.out.println("\nWould you like to confirm your purchase?");
            System.out.println("1. Confirm ✔\uFE0F");
            System.out.println("2. Go Back ↩\uFE0F");
            System.out.println("0. Cancel Order ❌");

            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1" -> {
                    System.out.println("Purchase confirmed. Thank you for shopping with us!");
                    ReceiptFileManager.saveReceipt(order, receiptTime);
                    order.clearOrder();
                    display();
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
                default -> System.out.println("\nInvalid option");
            }
        }
    }

    public void removeItemMenu(Scanner myScanner) {
        if (order.isEmpty()) {
            System.out.println("Order is already empty!");
            return;
        }

        while (true) {
            System.out.println("\nSelect an item to remove:");

            for (int i = 0; i < order.getItems().size(); i++) {
                OrderItem item = order.getItems().get(i);
                System.out.println((i + 1) + ". " + item.removePrint());
            }

            System.out.println("0. Go Back ↩\uFE0F");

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
                //
            }
            System.out.println("\nInvalid option");
        }
    }
}
