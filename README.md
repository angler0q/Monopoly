# Monopoly Game (Java)

## Overview
This project is a simplified implementation of the classic Monopoly board game written in Java. Players move across the board, buy properties, pay rent, and manage their money. The goal is to bankrupt other players and remain the last player in the game.

## Features
- Dice-based player movement
- Property purchase and upgrades
- Rent payment system
- Chance and Community Chest cards
- Bank system
- Turn-based gameplay
- Save and load functionality
- Game log tracking actions

## Architecture
The project follows the MVP (Model–View–Presenter) pattern:
- Model: contains game logic and state
- View: handles the user interface (JavaFX)
- Presenter: connects model and view

This separation improves readability, testability, and maintainability.

## OOP Principles

### Generalization
Base classes such as `Tile`, `Card`, and `GameEvent` are extended by more specific classes.

### Inheritance
Examples:
- `Tile` -> `Property`, `GoTile`, `JailTile`
- `Card` -> `ChanceCard`, `CommunityChestCard`

### Polymorphism
- Runtime: different implementations of `onLand()` depending on tile type
- Compile-time: constructor overloading

### Encapsulation
Each class manages its own data and behavior.

### Abstraction
Abstract classes like `Tile` define common structure for all tiles.

### Composition
`Board` is composed of multiple `Tile` objects.

### Aggregation
`Game` contains `Player` objects that can exist independently.

## Design Patterns

### Command Pattern
Game actions are implemented as commands:
- RollDiceCommand
- BuyPropertyCommand
- UpgradePropertyCommand
- EndTurnCommand

### State Pattern
Controls player turn flow:
- WaitingForRollState
- WaitingForBuyState
- TurnFinishedState

### Observer Pattern
UI updates automatically when the game state changes.

### Factory + Reflection
`BoardFactory` dynamically creates tiles.

### Strategy Pattern
Card effects use different strategies:
- MoneyEvent
- GoToJailEvent
- MoveRelativeEvent

## Technologies
- Java
- JavaFX
- Maven
- JUnit

## User Interface
The application consists of:
- Main menu (start, load, rules, exit)
- Player setup screen
- Game screen with board, controls, player info, and log

## Testing
Unit tests are implemented using JUnit and cover:
- Player logic
- Game flow
- Property behavior
- Dice and bank functionality

## Save and Load
Game state is saved and loaded using serialization.

## How to Run

Requirements:
- Java installed
- Maven installed

Steps:
1. Open the project in IntelliJ IDEA
2. Configure Maven
3. Run the following command:
- mvn clean javafx:run