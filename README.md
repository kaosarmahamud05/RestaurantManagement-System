# Restaurant Management System

[![Java CI](https://github.com/kaosarmahamud05/RestaurantManagement-System/actions/workflows/java-ci.yml/badge.svg?branch=main)](https://github.com/kaosarmahamud05/RestaurantManagement-System/actions/workflows/java-ci.yml)

A Java console application for managing a restaurant menu, recording customer orders, printing bills, and reviewing sales.

## Features

- View the food menu and its prices.
- Add, update, and remove menu items.
- Record orders with customer details and multiple food items.
- Calculate order subtotals and add 5% VAT.
- Print customer bills, view order history, and see total sales.
- Run a separate customer-facing menu and ordering flow.
- Validate numeric input, prices, food IDs, and order quantities.

## Requirements

- Java Development Kit (JDK) 8 or later
- A terminal or command prompt

The project uses only the Java standard library; no external dependencies or build tools are required.

GitHub Actions compiles the project with JDK 8 and JDK 17 and smoke-tests both application entry points on pushes and pull requests to `main`.

## Run the application

Clone the repository and move into the project directory:

```bash
git clone https://github.com/kaosarmahamud05/RestaurantManagement-System.git
cd RestaurantManagement-System
```

Create an output directory and compile the source files into it:

```bash
mkdir out
javac -d out Customer.java CustomerMain.java Food.java Main.java Order.java OrderItem.java Person.java Restaurant.java RestaurantManagement.java
```

Start the restaurant management menu:

```bash
java -cp out Main
```

To start the customer-facing menu instead, run:

```bash
java -cp out CustomerMain
```

The commands above work in macOS, Linux, and Windows terminals with Java on the `PATH`.

## Using the application

The restaurant management menu lets you view and maintain the menu, record orders, view bills and order history, and display a sales report. The customer menu lets customers view available food and place an order.

The menu starts with these items:

| ID | Food | Price |
| ---: | --- | ---: |
| 1 | Burger | 250 |
| 2 | Pizza | 550 |
| 3 | Pasta | 300 |
| 4 | Chicken Fry | 180 |
| 5 | Coffee | 120 |

The application displays prices as numeric amounts; the sales report labels totals as BDT. Each order total includes 5% VAT.

## Project structure

| File | Purpose |
| --- | --- |
| `Main.java` | Entry point for the restaurant management application |
| `RestaurantManagement.java` | Management menu and user input |
| `CustomerMain.java` | Customer-facing menu and ordering flow |
| `Restaurant.java` | Menu, order, and sales operations |
| `Food.java` | Menu item model |
| `Person.java`, `Customer.java` | Customer model |
| `Order.java`, `OrderItem.java` | Order details, line items, and bill calculations |

## Data and limitations

Menu changes and orders are held in memory while the application is running. They are not saved to a file or database, so they are reset when the program exits. The customer-facing and management menus each start their own application session.

## License

No license is currently included. Unless a license is added, the project is not granted for reuse, modification, or redistribution by default.
