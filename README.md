# HCL Training – Java Programming

A collection of Java programming exercises and hands-on assignments completed during HCL training. This repository documents my practice with object-oriented programming (OOP), Java collections, exception handling, and basic problem-solving.

## Projects

### 1. Courier Box Packing System

**Source:** [`courierboxpacking.java`](courierboxpacking.java)

A simple console-based Java program that places items into boxes according to their weight. The program checks the boxes in order and selects the **first box with enough remaining capacity**.

#### Features
- Accepts an item name and integer weight from the user.
- Supports multiple items until the user enters `exit`.
- Uses three boxes with different weight limits.
- Tracks the remaining capacity of each box.
- Shows the items stored in every box.
- Handles invalid weights, non-numeric input, and items that do not fit.

#### Box Capacities

| Box | Maximum Capacity |
| --- | ---: |
| Small | 5 kg |
| Medium | 10 kg |
| Large | 20 kg |

#### Java Concepts Used

| Concept | Implementation |
| --- | --- |
| Classes and objects | `Item`, `Box`, `BoxManager`, and `courierboxpacking` |
| Encapsulation | Private fields and getter methods |
| Interface | `Packing` |
| Custom exception | `InvalidWeightException` |
| Collection | `ArrayList` stores item names in insertion order |
| User input | `Scanner` |
| Control flow | Loops and conditional statements |

#### How to Run

Make sure Java JDK is installed. Then run these commands in a terminal from the repository directory:

```bash
javac courierboxpacking.java
java courierboxpacking
```

#### Sample Input and Output

```text
Enter item name: Book
Enter item size: 3
Enter item name: Bag
Enter item size: 7
Enter item name: Machine
Enter item size: 15
Enter item name: Pen
Enter item size: -2
Invalid weight
Enter item name: Table
Enter item size: 25
No space available
Enter item name: exit
Small Box: [Book]
Medium Box: [Bag]
Large Box: [Machine]
```

> **Note:** The program asks for `item size`, but processes the entered number as the item's weight. Boxes are checked in Small → Medium → Large order, using their **remaining** capacity. The `exit` command is case-insensitive.

## Learning Objectives

- Understand how to organize a Java program using multiple classes.
- Practice encapsulation and interfaces.
- Use collections to store data.
- Handle incorrect input with exceptions.
- Apply simple first-fit packing logic.

## Future Updates

More Java training assignments and practice programs may be added as the training progresses.

## Author

**Sachin Deepak S**  
[GitHub Profile](https://github.com/Sachin-deepak-S)
