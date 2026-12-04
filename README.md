# Nori Cat Poké 🐾

**Capstone 2 · Custom Food Shop Application**  
Year Up United · Software Application Development · Fall 2026 · Sama Durani

## About

Nori Cat Poké is a Java console app for a fictional poke shop. I wanted it to feel like ordering at a little neighborhood counter, so I made Nori the shop’s mascot and gave her a spot peeking over the welcome sign.

Customers can build a poke bowl from scratch or start with one of Nori’s Picks, add drinks and sides, and check out to get a text receipt. I built this project to practice Java interfaces, inheritance, streams, and advanced OOP.

## Features

- **Build your own bowl.** Choose a base, size, protein, toppings, included sides, and sauce. The menus show the price of premium toppings and extra portions before you select them.
- **Make it a sushi burrito.** Get the same custom order wrapped in nori at the same price.
- **Customize Nori’s Picks.** Choose from five signature bowls. Edit the toppings, included sides, or sauce and see the price update as you go.
- **Add drinks and sides.** Pick a drink size and flavor, or add miso soup or gyoza. The newest item appears last in the order.
- **Review and check out.** See each item and the total before confirming. Confirmed orders generate a timestamped text receipt. If you start to cancel an order, the app shows what’s in it and gives you a chance to keep it.

## How to run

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

Receipts are saved in `receipts/` with filenames in the format `yyyyMMdd-HHmmss.txt`.

## UML and project structure

[UML diagram (PDF)](docs/nori-cat-poke-uml.pdf) · [Feature Branches diagram (PDF)](docs/feature-branches-diagram.pdf) · [FigJam UML Link](https://www.figma.com/board/EWzI1OlSTRoelAnguRXosJ/Nori-Cat-Poke---UML-Diagram?node-id=0-1&p=f&t=Rl83hroNb6N9a5RJ-0) · [Project board](https://github.com/users/sdurani/projects/3/views/1)

| Package | Responsibility |
|---|---|
| `models` | Holds orders and menu items and calculates prices. |
| `enumerations` | Defines the menu choices and size-based rates. |
| `controllers` | Tracks the active order and collects custom bowl choices. |
| `ui` | Displays the screens and handles navigation. |
| `util` | Shares input validation, console styling, order formatting, and receipt writing. |


## Screenshots

### Welcome screen
![Nori peeking over the welcome sign](docs/screenshots/welcome.png)

### Nori’s Picks
![Customizing a signature bowl and reviewing its price](docs/screenshots/signature-bowl.png)

### Checkout and receipt
![Itemized checkout with the order total](docs/screenshots/checkout.png)
![Saved Nori Cat Poké receipt](docs/screenshots/receipt.png)

## Future updates

- **Edit an item after adding it.** Let customers reopen a bowl, change its toppings or sauce, and see the total update before checkout.
- **Remove individual items.** Let customers take a bowl, drink, or side out of an order they’re still building.
- **Browse past receipts.** Add an order history screen for admin that reads saved receipts from the `receipts/` folder.
- **Rotate Nori’s Picks.** Add seasonal signature bowls and limited-time toppings.