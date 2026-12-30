# Vending Machine

A console program in Java for running a small cookie cart: keep a menu of items, track stock, sell items and see the profit.

**Built:** October 25 to November 10, 2022, for grade 12 computer science.

## Credits

- Skeleton code by our teacher, Mr. Di Antonio
- Written by Michael Salama, Matthew Tian and Dario Baric

The comment at the top of most files says who worked on it.

## What it does

- **Item maintenance:** add and remove items, and update how many are in stock
- **Sell items:** build an order, change or clear it, then cash out
- **Item lookup:** see what is in stock, what has run out, or one item by name or ID
- **Business status:** show the profit from sales
- **Cookie catastrophe:** a 1 in 4 chance that the Cookie Monster eats half of the cookies

## Run it

You need a Java JDK (8 or newer).

```
javac -d out src/*.java
java -cp out Main
```

## Code

| File | What it does |
|---|---|
| `Main.java` | Menus and the cookie catastrophe |
| `itemMaintenance.java` | The list of items and their stock |
| `item.java` | One item: name, ID, description, price, cost and quantity |
| `Customer.java` | The current order, receipt and profit |
| `Utils.java` | Input checking and random numbers |
| `vendingMachine.java` | The vending machine class from the assignment, which the menu doesn't use |

## Updates

The 2022 version was unfinished and didn't compile. It was fixed in December 2026. The first commit has the original code, and the second has the changes:

- Fixed the compile errors and removed two unused draft files
- Fixed the menu, which rejected every choice
- Connected the menu options to the item list, orders and profit
- Fixed item prices and costs being swapped
