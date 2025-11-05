# Cursed Path - OOP Mini Project

A console-based adventure game built with Java, demonstrating Object-Oriented Programming principles.

## Game Overview

Cursed Path is a turn-based adventure game where you control a hero navigating through a cursed map filled with monsters. The game features:

- **Exploration Mode**: Navigate a 15x10 grid-based map
- **Combat System**: Turn-based battles with melee and ranged attacks
- **File Persistence**: Save/load game state and track progress
- **OOP Design**: Clean separation of concerns with entities, scenes, and game management

## Game Features

### Map Elements
- **P** - Player (You)
- **E** - Enemy (Monsters)
- **C** - Collision (Walls)
- **H** - Healing Tile (+20 HP)
- **X** - Exit Door (Appears after defeating all enemies)
- **_** - Walkable Path

### Controls
- **W** - Move Up
- **S** - Move Down
- **A** - Move Left
- **D** - Move Right
- **Q** - Shoot Arrow
- **I** - Show Inventory

### Combat Options
- **1** - Melee Attack (10-25 damage)
- **2** - Arrow Attack (15-35 damage, limited arrows)
- **3** - Flee from battle

## Project Structure

```
CursedPath/
├── src/
│   ├── Main.java                 # Entry point
│   ├── game/
│   │   ├── Game.java            # Main game loop and state management
│   │   └── GameState.java       # Game state enum
│   ├── entities/
│   │   ├── Entity.java          # Base entity class
│   │   ├── Player.java          # Player character
│   │   └── Enemy.java           # Enemy monsters
│   ├── scenes/
│   │   ├── MenuScene.java       # Main menu
│   │   ├── BattleScene.java     # Combat system
│   │   └── ExplorationScene.java # Map exploration
│   └── utils/
│       └── FileHandler.java     # File I/O utilities
└── README.md
```

## OOP Concepts Demonstrated

### 1. **Inheritance**
- `Player` and `Enemy` classes extend the base `Entity` class
- Common properties like health, position, and combat methods are inherited

### 2. **Encapsulation**
- Private fields with public getter/setter methods
- Controlled access to internal game state
- File operations encapsulated in utility classes

### 3. **Polymorphism**
- Abstract methods in `Entity` class implemented differently in `Player` and `Enemy`
- Different attack behaviors for melee vs arrow attacks

### 4. **Abstraction**
- `Entity` class provides abstract interface for all game entities
- Scene classes abstract different game states

### 5. **Composition**
- `Game` class composes different scene objects
- `ExplorationScene` manages player and enemy objects

## File Handling

The game uses file persistence to maintain game state:

### player.txt
- Stores player health and arrow count
- Updated after each battle
- Contains "Player Won" upon victory

### enemy.txt
- Stores enemy IDs and health values
- Updated after each battle
- Tracks remaining enemy HP for potential fleeing

### game_save.txt
- Stores complete game state for save/load functionality
- Player position and progress

## How to Run

1. **Compile the game:**
   ```bash
   javac -d . src/*.java src/game/*.java src/entities/*.java src/scenes/*.java src/utils/*.java
   ```

2. **Run the game:**
   ```bash
   java Main
   ```

## Game Flow

1. **Main Menu**: Start new game, load saved game, or exit
2. **Exploration**: Navigate the map, avoid or engage enemies
3. **Combat**: Turn-based battles when encountering enemies
4. **Victory**: Defeat all 7 enemies and reach the exit door
5. **Game Over**: Player health reaches zero

## Technical Details

- **Language**: Java
- **Platform**: Console-based (VS Code terminal compatible)
- **Map Size**: 15x10 grid
- **Enemies**: 7 monsters with random movement
- **Player Stats**: 100 HP, 10 arrows maximum
- **File Format**: Plain text for easy debugging and modification

## Future Enhancements

- Multiple map levels
- Different enemy types with unique abilities
- Inventory system with items and equipment
- High score tracking
- Sound effects and improved visuals