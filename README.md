# Terlatro

> **Status:** Work in Progress (WIP) — Active Development

A terminal-based poker roguelike inspired by *Balatro*, built in Java with zero external dependencies. Play poker hands to beat escalating Blind score targets, earn money, and buy Jokers in the shop between rounds.

---

## Features

- **Standard 52-Card Deck & Hand Management:** Draw an 8-card hand sorted by rank, select up to 5 cards to play or discard, and automatically draw replacements from the remaining deck.
- **ASCII Card Displays & Unicode Suits:** Renders your hand and selected cards side-by-side in the terminal using ASCII card frames (`top`, `mid`, `bot`) with Unicode suit symbols (`♠`, `♥`, `♦`, `♣`) and UTF-8 console setup.
- **Poker Hand Evaluation & Scoring:** Evaluates High Card, Pair, Two-Pair, Three of a Kind, Straight, Flush, and Full House using `Chips × Mult` scoring.
- **Animated Joker Triggers & Score Transfer:** Joker effects trigger step-by-step with timed pauses (`Game.wait`), followed by a live score-transfer animation into your total score and an ASCII art victory screen.
- **Background Music:** Loops `/audio/balatro.wav` continuously via `javax.sound.sampled` (`BackgroundMusic`) during a run and stops automatically on win or loss.
- **Blinds & Boss Blinds:** Escalating score thresholds across Small Blind, Big Blind, and Boss Blind (`The Club`, `The Flint`, `The Ox`, `The Window`, and `Violet Vessel` models implemented).
- **Joker Shop:** Earn cash from clearing Blinds and remaining hands, then spend it in the between-round shop on randomized Jokers (`Joker`, `Greedy Joker`, `Lusty Joker`, `Wrathful Joker`, `Gluttonous Joker`, `Half Joker`, `Banner`, and `The Duo`).
- **Terminal Launcher & Screen Control:** Includes cross-platform screen clearing (`Clear`) and automatic fullscreen terminal relaunching (`FullscreenLauncher`).
- **Zero External Dependencies:** Built strictly with the Java Standard Library (`javax.sound.sampled` for audio).

---

## Project Structure

All source files live in `Terlatro/src/terlatro/` (with audio assets in `Terlatro/src/audio/`):

| Class | Responsibility |
| :--- | :--- |
| `Main` | Entry point, UTF-8 console setup, round loop (`gameScreen`), ASCII card display (`displayCards`), score animation, and Joker `shop` |
| `Game` | Tracks current run state (`score`, `chips`, `mult`, `money`) and provides `wait` timing helpers |
| `BackgroundMusic` | Loads and loops `/audio/balatro.wav` using `javax.sound.sampled.Clip` |
| `Card` | Abstract base class for all cards (name, description, cost, sell value) |
| `PlayingCard` | Standard playing cards with `Suit`, `Rank`, chip values, and ASCII card rendering (`top`, `mid`, `bot`) |
| `JokerCard` | Joker cards with `Rarity` tiers and preset `JokerType` stats |
| `GroupOfCards<T>` | Generic card container, deck builder, hand drawing, combo detection, and animated Joker scoring |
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

From the `Terlatro/` project directory, compile the source files and copy the audio resources:

```bash
javac -d bin src/terlatro/*.java
cp -r src/audio bin/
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
