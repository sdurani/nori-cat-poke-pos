# Nori Cat Poké 🍣

**Capstone 2 · Custom Food Shop Application**  
Year Up United · Software Application Development · Fall 2026

## 🐾 About

Nori Cat Poké is a Java console app for a fictional poke shop. I wanted it to feel like ordering at a little neighborhood counter, so I made Nori the shop’s mascot and gave her a spot peeking over the welcome sign.

Customers can build a bowl from scratch or start with one of Nori’s Picks, add drinks and sides, and check out to get a text receipt. I built this project to practice object-oriented design, Java streams, input validation, and file I/O.

## 🥢 Features

- **Build your own bowl.** Choose a base, size, protein, toppings, included sides, and sauce. The menus show prices for premium toppings and extra portions before you select them.
- **Make it a sushi burrito.** Get the same custom order wrapped in nori at the same price.
- **Customize Nori’s Picks.** Choose from five cat-themed signature bowls. Add or remove toppings and included sides, change the sauce, and see the price update as you go.
- **Add drinks and sides.** Pick a drink size and flavor, or add miso soup or gyoza. The newest item appears last in the order.
- **Review and check out.** See each item and the total before confirming. Confirmed orders generate a timestamped text receipt.
- **Double-check before canceling.** The app shows the current order and total, asks for confirmation, and lets customers keep their order if they change their mind.

## ▶️ How to Run

**Requirements** Java 17 and IntelliJ IDEA, or Java 17 and Maven for the terminal.

1. Clone this repository and open the project folder in IntelliJ IDEA.
2. Set the project SDK to Java 17 and let IntelliJ load `pom.xml`.
3. Open [Main.java](src/main/java/com/noricatpoke/Main.java) and run `Main.main()`.
4. Choose **1) New Order** to get started.

To run from the terminal, enter these commands from the project root:

```bash
mvn compile
java -cp target/classes com.noricatpoke.Main
```

After you confirm checkout, the app saves a text receipt in `receipts/` with a filename in the format `yyyyMMdd-HHmmss.txt`.

## 🧩 UML Diagram

![Nori Cat Poké UML class diagram](docs/screenshots/nori-cat-poke-uml.png)

[UML PDF (for better readability)](docs/nori-cat-poke-uml.pdf) · [FigJam UML Link](https://www.figma.com/board/EWzI1OlSTRoelAnguRXosJ/Nori-Cat-Poke---UML-Diagram?node-id=19441-302)

## 📁 Project Structure

```text
nori-cat-poke-pos/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   ├── nori-cat-poke-uml.pdf
│   └── screenshots/
│       ├── checkout.png
│       ├── nori-cat-poke-uml.png
│       ├── receipt.png
│       ├── signature-bowl.png
│       └── welcome.png
└── src/
    └── main/
        └── java/
            └── com/noricatpoke/
                ├── Main.java
                ├── controllers/
                │   ├── BowlCustomizer.java
                │   └── OrderManager.java
                ├── enumerations/
                │   ├── BowlBase.java
                │   ├── BowlSize.java
                │   ├── DrinkFlavor.java
                │   ├── DrinkSize.java
                │   ├── PreparationType.java
                │   ├── Protein.java
                │   ├── Sauce.java
                │   ├── SideType.java
                │   └── Topping.java
                ├── models/
                │   ├── Drink.java
                │   ├── MenuItem.java
                │   ├── Order.java
                │   ├── PokeBowl.java
                │   ├── Side.java
                │   └── SignatureBowl.java
                ├── ui/
                │   ├── BowlScreen.java
                │   ├── CheckoutScreen.java
                │   ├── DrinkScreen.java
                │   ├── HomeScreen.java
                │   ├── OrderScreen.java
                │   ├── Screen.java
                │   └── SideScreen.java
                └── util/
                    ├── ConsoleTheme.java
                    ├── OrderFormatter.java
                    ├── ReceiptWriter.java
                    └── UserInterface.java
```

[GitHub Project Board](https://github.com/users/sdurani/projects/3/views/1) · [Feature Branch Diagram](https://www.figma.com/board/EWzI1OlSTRoelAnguRXosJ/Nori-Cat-Poke---UML-Diagram?node-id=19404-323)


## 📸 Screenshots

### Welcome Screen

![Nori peeking over the welcome sign](docs/screenshots/welcome.png)

### Nori’s Picks

![Customizing a signature bowl and reviewing its price](docs/screenshots/signature-bowl.png)

### Checkout

![Itemized checkout showing the current order and total](docs/screenshots/checkout.png)

### Saved Receipt

![Saved Nori Cat Poké receipt with an itemized total](docs/screenshots/receipt.png)

## 🌱 Future Updates

- **Edit an item after adding it.** Let customers reopen a bowl, change its toppings or sauce, and see the total update before checkout.
- **Remove individual items.** Let customers take a bowl, drink, or side out of the current order.
- **Browse past receipts.** Add an admin screen that reads saved receipts from the `receipts/` folder.
- **Rotate Nori’s Picks.** Add seasonal signature bowls and limited-time toppings.