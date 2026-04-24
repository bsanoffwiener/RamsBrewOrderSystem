# Ram's Brew Coffee Shop Order Builder

## Team Members

* Benjamin Sanoff-Wiener

## Course

Farmingdale State College

## Project Name

RamsBrewOrderSystem

## Repository Name

RamsBrewOrderSystem

---

# Project Overview

The Ram's Brew Coffee Shop Order Builder is a Java application that simulates a coffee shop ordering system. Customers can order beverages, customize drinks, and choose different order service types.

This project demonstrates the use of multiple Object-Oriented Design Patterns:

* **Factory Pattern** – Creates beverage objects
* **Builder Pattern** – Builds customized beverages step-by-step
* **Strategy Pattern** – Handles different order types

---

# Menu Options

## Beverages

* Coffee (Hot / Iced)
* Latte (Hot / Iced)
* Cappuccino
* Tea (Hot / Iced)

## Customizations

* Size: Small, Medium, Large
* Milk: Whole, Skim, Almond, Oat, Soy
* Shots: 1, 2, 3 *(espresso drinks only)*
* Sweetener: Sugar, Honey, Stevia, None

## Order Types

* Dine-In
* Take-Out
* Mobile Order

---

# Design Patterns Used

## 1. Factory Pattern

Used to create beverage objects without exposing object creation logic.

Example:

```java
factory.createBeverage("latte", "Iced");
```

---

## 2. Builder Pattern

Used to customize beverages step-by-step.

Example:

```java
new CustomBeverageBuilder(beverage)
    .setSize("Large")
    .setMilk("Oat")
    .setShots(2)
    .setSweetener("Honey")
    .build();
```

---

## 3. Strategy Pattern

Used to define order service types.

Example:

```java
new Order(new TakeOutOrder());
```

---

# Project Structure

```text
src/
│── Beverage.java
│── Coffee.java
│── Latte.java
│── Cappuccino.java
│── Tea.java
│── BeverageFactory.java
│── RamsBrewBeverageFactory.java
│── BeverageBuilder.java
│── CustomBeverageBuilder.java
│── OrderType.java
│── DineInOrder.java
│── TakeOutOrder.java
│── MobileOrder.java
│── Order.java
│── OrderDriver.java
```

---

# How to Run

## In IntelliJ IDEA

1. Open IntelliJ IDEA
2. Open project folder `RamsBrewOrderSystem`
3. Locate `OrderDriver.java`
4. Run `main()` method

---

# Sample Output

```text
Ram's Brew Coffee Shop Order
Order Type: Take-Out
-----------------------------
Latte (Iced), Size: Large, Milk: Oat, Shots: 2, Sweetener: Honey
Tea (Hot), Size: Medium, Milk: N/A, Shots: N/A, Sweetener: Stevia
```

---


# Notes

* Invalid beverage types throw an exception
* Unsupported customizations are ignored where necessary
* Code follows object-oriented principles

---

# Author

Created for Farmingdale State College Lab Assignment.
