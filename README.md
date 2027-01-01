# HCL Training | Java Programming

Seven Java exercises and one interactive courier packing project from my HCL training. The exercises progress from building simple classes to handling exceptions and using generic collections.

## Daily exercises

| Day | Program | What to look for |
| --- | --- | --- |
| 01 | [EmployeeProfile](day01/EmployeeProfile.java) | Create separate manager and trainee objects and print their details. |
| 01 | [HotelProfile](day01/HotelProfile.java) | Update a hotel's category through a setter and read its name through a getter. |
| 01 | [TextBoxStyle](day01/TextBoxStyle.java) | Set text and styling properties and validate the font size. |
| 02 | [HospitalDirectory](day02/HospitalDirectory.java) | Loop through a single array of staff members. Each role supplies its own details. |
| 02 | [DivisionDemo](day02/DivisionDemo.java) | Catch division by zero and continue with a valid calculation. |
| 02 | [WalletDemo](day02/WalletDemo.java) | Reject invalid payments and check that failed transactions leave the balance unchanged. |
| 03 | [GenericListDemo](day03/GenericListDemo.java) | Use [PracticeList<T>](day03/PracticeList.java) for both subject names and integer scores. |

## Run the exercises

Install a JDK and open a terminal in the repository root. Compile the exercises once, then run any example by its package and class name.

```bash
javac -d out day01/*.java day02/*.java day03/*.java
```

```bash
java -cp out day01.EmployeeProfile
java -cp out day01.HotelProfile
java -cp out day01.TextBoxStyle
java -cp out day02.HospitalDirectory
java -cp out day02.DivisionDemo
java -cp out day02.WalletDemo
java -cp out day03.GenericListDemo
```

The exercises use the Java standard library and built-in sample data. The courier project below accepts keyboard input.

## Day 2 project · Courier Box Packing System

**Source:** [`courierboxpacking.java`](courierboxpacking.java)

A simple console-based Java program that places items into boxes according to their weight. The program checks the boxes in order and selects the **first box with enough remaining capacity**.

### Features
- Accepts an item name and integer weight from the user.
- Supports multiple items until the user enters `exit`.
- Uses three boxes with different weight limits.
- Tracks the remaining capacity of each box.
- Shows the items stored in every box.
- Handles invalid weights, non-numeric input, and items that do not fit.

### Box Capacities

| Box | Maximum Capacity |
| --- | ---: |
| Small | 5 kg |
| Medium | 10 kg |
| Large | 20 kg |

### Java Concepts Used

| Concept | Implementation |
| --- | --- |
| Classes and objects | `Item`, `Box`, `BoxManager`, and `courierboxpacking` |
| Encapsulation | Private fields and getter methods |
| Interface | `Packing` |
| Custom exception | `InvalidWeightException` |
| Collection | `ArrayList` stores item names in insertion order |
| User input | `Scanner` |
| Control flow | Loops and conditional statements |

### How to Run

Run these commands from the repository root. The courier class has no package, so use its lowercase name.

```bash
javac -d out courierboxpacking.java
java -cp out courierboxpacking
```

### Sample Input and Output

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

## Author

**Sachin Deepak S**  
[GitHub Profile](https://github.com/Sachin-deepak-S)
