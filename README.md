# Millionesa Food App


## Description of the Project

This is a basic food shop app in which a user can select and customize multiple food items. Particularly Milanesas (Think of a Schnitzel, but better)
and then have a receipt of their order printed out and saved internally as a .txt file

## Features

- Choose predefined Milanesas or build your own.
- Add as many Sides and Drinks as you'd like.
- Remove any items you want from your order before checking out.

## User Stories

- As a customer, I want to customize my milanesa with different toppings, sauces, and sizes so that I can create a meal that matches my preferences.
- As a customer, I want to add milanesas, drinks, and snacks to a single order so that I can purchase an entire meal in one transaction.
- As a food truck employee, I want to generate and save a receipt after an order is confirmed so that I can provide a record of the purchase and keep track of completed sales.
## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

- The `receipts` folder sits at the project root, next to `src`. It contains one prewritten receipt example. 
- This is where all new receipts will be saved to.

## Technologies Used

- Java 17
- IntelliJ IDEA

## Project Diagram

![Project diagram](images/MillionesaFoodAppDiagram.png)

## Demo

![Build Milanesa 1](images/BuildMilanesa1.png)

![Build Milanesa 2](images/BuildMilanesa2.png)

![Build Milanesa 3](images/BuildMilanesa3.png)

![Buy Drink](images/BuyDrink.png)

![Buy Snack](images/BuySnack.png)

![Buy Snack](images/BuySnack.png)

![Remove Item](images/RemoveItem.png)

![Buy Signature Item](images/BuySignatureItem.png)

![CheckOut 1](images/CheckOut1.png)

![CheckOut 2](images/CheckOut2.png)

## A piece of code I am proud of

```java
// Snippet from HomeScreen class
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
```
The piece of code I’m most proud of is the removeItemMenu() feature. 
It was one of the last major features I added, and I expected it to take a while because it needed to work with every item in an order. 
Surprisingly, it came together pretty quickly because of how I had structured the rest of the project.

Since Milanesa, Drink, and Snack all implement the same OrderItem interface, 
the menu can treat them the same way without needing separate logic for each type. 
Each item is responsible for its own display text through removePrint(), 
and the menu just handles showing the options and removing the selected item.

What I like most about this feature is that it showed me that the design decisions I made earlier were actually paying off. 
Instead of having to rewrite a lot of code, I was able to build the feature on top of the structure that was already there, 
which was pretty satisfying and helped validate my previous work.

## Future Work

- Add ability to remove toppings from signature items.
- Add payment options and change calculation.
- Fix potential stack overflow issue in `HomeScreen`.

## Resources


- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>

## Author


- **Fabricio Leonel Baliño @ https://github.com/FabricioB44**

## Thanks

- Thank you to Raymond Maroun for guiding me with Java and pushing me to better document my code!