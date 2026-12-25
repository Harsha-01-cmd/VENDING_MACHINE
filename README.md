# Vending Machine Low-Level Design

A Java implementation of a vending machine that demonstrates inventory management, coin handling, product selection, dispensing, change return, and the State design pattern.

## Features

- Load named products and quantities into inventory
- Select an item by its machine code
- Insert denominations of 1, 5, 10, and 25 cents
- Calculate payment balance and dispense change
- Track and reduce item stock
- Model valid machine transitions with explicit state classes
- Demonstrate refund behavior and idle-state reset

## Design

The system separates product data, inventory operations, machine orchestration, and state behavior:

| Package | Responsibility |
| --- | --- |
| `vendingmachine.entity` | Defines `Item` and `Inventory` |
| `vendingmachine.enums` | Defines supported `Coin` denominations |
| `vendingmachine.state` | Implements vending-machine states |
| `vendingmachine` | Coordinates the machine and provides the demo |

The machine uses the **State pattern** for `IdleState`, `ItemSelectedState`, `HasMoneyState`, and `DispensingState`. `VendingMachine` acts as the context and delegates operations to the active state, keeping transition rules close to the behavior they control.

A PlantUML class diagram is available in [`diagrams/vendingmachine-class-diagram-light.puml`](src/main/java/vendingmachine/diagrams/vendingmachine-class-diagram-light.puml).

## Requirements

- Java 17 or later
- Maven 3.8 or later

## Build and Run

Compile the project:

```bash
mvn clean compile
```

Run the demo:

```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Without the Maven Exec plugin, compile and run directly:

```bash
javac --release 17 -d target/classes $(find src/main/java -name "*.java")
java -cp target/classes org.example.Main
```

## Example Flow

The demo adds Coke, Pepsi, and Water, then:

1. Selects item `A1`
2. Inserts two dimes and a nickel
3. Dispenses the selected Coke
4. Selects item `B1`
5. Inserts a quarter
6. Dispenses Water and returns 15 cents as change

## State Transitions

```text
Idle
  -> ItemSelected when a stocked item is selected
ItemSelected
  -> HasMoney when inserted coins cover the item price
  -> Idle when the transaction is refunded
HasMoney
  -> Dispensing while the item is delivered
  -> Idle after change is returned
Dispensing
  -> Idle after reset
```

## Extend the Design

The implementation can be extended with thread-safe inventory access, persistence, multiple currency denominations, exact-change handling, cancellation/refund transitions, product restocking APIs, or a user interface.
