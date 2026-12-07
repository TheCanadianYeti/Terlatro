# Terlatro

> **Status:** Work in Progress (WIP) — Active Development

A terminal-based poker roguelike inspired by *Balatro*, built in Java with zero external dependencies. Play poker hands to beat escalating Blind score targets, earn money, and buy Jokers in the shop between rounds.

---

## Features

- **Standard 52-Card Deck & Hand Management:** Draw an 8-card hand, select up to 5 cards to play or discard, and automatically draw replacements.
- **Poker Hand Evaluation & Scoring:** Evaluates High Card, Pair, Two-Pair, Three of a Kind, Straight, Flush, and Full House using `Chips × Mult` scoring.
- **Blinds & Boss Blinds:** Escalating score thresholds across Small Blind, Big Blind, and Boss Blind (`The Club`, `The Flint`, `The Ox`, `The Window`, and `Violet Vessel` models implemented).
- **Joker Shop:** Earn cash from clearing Blinds and remaining hands, then spend it in the between-round shop on randomized Jokers (`Joker`, `Greedy Joker`, `Lusty Joker`, `Wrathful Joker`, `Gluttonous Joker`, `Half Joker`, `Banner`, and `The Duo`).
- **Terminal Launcher & Screen Control:** Includes cross-platform screen clearing (`Clear`) and automatic fullscreen terminal relaunching (`FullscreenLauncher`).
- **Zero External Dependencies:** Built strictly with the Java Standard Library.

---

## Project Structure

All source files live in `src/terlatro/`:

| Class | Responsibility |
| :--- | :--- |
| `Main` | Entry point, round loop (`gameScreen`), and Joker `shop` |
| `Game` | Tracks current run state (`score`, `chips`, `mult`, `money`) |
| `Card` | Abstract base class for all cards (name, description, cost, sell value) |
| `PlayingCard` | Standard playing cards with `Suit`, `Rank`, and chip values |
| `JokerCard` | Joker cards with `Rarity` tiers and preset `JokerType` stats |
| `GroupOfCards<T>` | Generic card container, deck builder, hand drawing, combo detection, and scoring |
| `Blind` | Small, Big, and Boss Blind definitions with Ante-based target scaling |
| `BossBlind` | Boss Blind types and modifier logic (`THE_CLUB`, `THE_FLINT`, `THE_OX`, `THE_WINDOW`, `VIOLET_VESSEL`) |
| `Player` | Abstract base class for player representation |
| `Clear` | Cross-platform console clearing utility |
| `FullscreenLauncher` | Relaunches the CLI in fullscreen/maximized mode on Windows, macOS, and Linux |

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or higher

### Build & Run

Compile the source files:

```bash
javac -d bin src/terlatro/*.java
```

Run the game:

```bash
java -cp bin terlatro.Main
```

To run in your current terminal without opening a new fullscreen window, pass `--no-fullscreen`:

```bash
java -cp bin terlatro.Main --no-fullscreen
```

*(Note: You can also open and run the project directly in Apache NetBeans using the included `build.xml` / `nbproject` configuration.)*

---

## Authors

- [Marcus Podnar](https://marcus.podnar.ca) | [GitHub](https://github.com/TheCanadianYeti) | [LinkedIn](https://www.linkedin.com/in/marcus-podnar-582187260/)
- [Jacob Milando](https://github.com/Puffmi)
- [Griffin Tattongeyer](https://github.com/Dark-Thorn)
