# ⚔️ RPG Guild System

A complete Object-Oriented Programming (OOP) project developed in Java to practice and demonstrate core OOP concepts through a RPG guild management system.

This project simulates characters, weapons, inventories, and missions while applying inheritance, composition, method overriding, and object relationships.

---

# 📚 Concepts Practiced

This project was built to practice:

- Object-Oriented Programming (OOP)
- Inheritance (`extends`)
- Method Overriding (`@Override`)
- Composition
- One-to-One Relationship (1:1)
- Many-to-Many Relationship (N:N)
- Bidirectional Relationships
- Constructors
- Methods
- `ArrayList`
- Object collaboration and system modeling

---

# 🏗️ Project Structure

## Character (Superclass)

Base class containing common attributes and behaviors.

Attributes:

- name
- level
- life
- weapon
- inventory
- missions

Methods:

- `showInfo()`
- `attack()`
- `acceptMission()`
- `showMissions()`

---

## Character Classes (Inheritance)

### ⚔️ Warrior
Specialized attack using melee combat.

### 🧙 Mage
Specialized magical attack.

### 🏹 Archer
Specialized ranged attack.

Each class extends `Character` and overrides the `attack()` method.

---

## Weapon

Represents the character's weapon.

Attributes:

- name
- damage

Relationship:

- Character → Weapon (1:1)

---

## Inventory

Represents the character inventory.

Attributes:

- gold
- numberOfPotions

Relationship:

- Character → Inventory (1:1)

---

## Mission

Represents missions available in the guild system.

Attributes:

- missionName
- difficulty
- reward
- characters

Relationship:

- Character ↔ Mission (N:N)

A character can accept multiple missions and a mission can contain multiple characters.

---

# 🔥 Relationships Used

## Composition

Character HAS:

- one Weapon
- one Inventory

---

## Inheritance

```text
Character
 ├── Warrior
 ├── Mage
 └── Archer
```

## Many-to-Many (N:N)

```text
Character ↔ Mission
```

Implemented using bidirectional relationships.

---

# ▶️ Example Output

```text
==============================
         WARRIOR
==============================

Name: Bryan
Level: 15
Life: 250
Weapon: Dragon Sword
Inventory: Gold - 500 : Potion - 3 un

The Warrior attacked
He dealt 35 damage

Bryan accepted:
 - Defeat the Dragon
 - Protect the Castle
```

---

# 🎯 Purpose of the Project

The main goal of this project was to strengthen my understanding of Java OOP by building a practical system instead of only studying theory.

This project focuses on learning through real object interaction and system design.

---

# 👨‍💻 Author

Developed by Bryan as part of his Java and Object-Oriented Programming learning journey.
