# Tennis Score Computer

A Java kata that computes and prints the score of a tennis game ball by ball.

## Rules

- Each player starts at 0 points.
- Points progress as: **0 → 15 → 30 → 40**.
- A player wins the game by reaching 40 and winning the next ball, **unless** both players are at 40 (Deuce).
- From **Deuce**, the next ball winner takes **Advantage**.
- From **Advantage**, winning the next ball wins the game; losing it returns to **Deuce**.

## Usage

Call `TennisGame.computeScore(String balls)` with a string of `'A'` and `'B'` characters, where each character represents a ball won by that player.

```java
TennisGame.computeScore("ABABAA");
```

Output:

```
Player A : 15 / Player B : 0
Player A : 15 / Player B : 15
Player A : 30 / Player B : 15
Player A : 30 / Player B : 30
Player A : 40 / Player B : 30
Player A wins the game
```

Processing stops as soon as a winner is declared — any remaining characters in the input are ignored.

## Input Validation

The method throws `IllegalArgumentException` in three cases:

| Condition | Message |
|---|---|
| `null` input | `Input must not be null` |
| Length > 50 | `Input too long: max 50 characters` |
| Unknown character | `Invalid character 'X': only 'A' or 'B' are allowed` |

## Project Structure

```
├── pom.xml
└── src/
    ├── main/java/tennis/
    │   └── TennisGame.java
    └── test/java/tennis/
        └── TennisGameTest.java
```

## Requirements

- Java 17+
- Maven 3.6+

## Run the tests

```bash
mvn test
```
