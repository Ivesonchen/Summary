# Design Card Game II 

| Field | Value |
| --- | --- |
| Company | Verkada |
| Difficulty | MEDIUM |
| Topics | SIMULATION, DESIGN |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/verkada/coding-questions/6977f6c391e8f239329f44db/practice?questionId=697d94b4b8c468a441586147 |

## Problem

You are provided with the core class and enum definitions for a standard card game, including `Suit`, `Rank`, `Card`, `Deck`, and `Player`. Each card is uniquely identified by a suit and a rank. The deck contains all 52 distinct combinations of suits (`"CLUBS"`, `"DIAMONDS"`, `"HEARTS"`, `"SPADES"`) and ranks (`"A"`, `"2"`, ..., `"10"`, `"J"`, `"Q"`, `"K"`). 

Your task is to implement a method that shuffles the deck, distributes all cards **evenly** among four players, and sorts each player's hand by suit and rank. Specifically, implement the `dealAndSortHands` method in the `Game` class. This method should:

1. Shuffle the deck.
2. Deal all 52 cards evenly to the four players, so that each player receives exactly 13 cards.
3. Sort each player's hand using the following order:

   * First by suit, in ascending order: `"CLUBS"` < `"DIAMONDS"` < `"HEARTS"` < `"SPADES"`
   * Then by rank, in ascending order: `"A"` < `"2"` < ... < `"10"` < `"J"` < `"Q"` < `"K"`

You may extend or modify the provided implementation as needed. After sorting, print each player's hand to verify correctness.

**Print Rules**

* **Header:** Print a line indicating the player's ID and card count: `"Player <x>: 13 cards"`, where `<x>` is the player's ID (1-indexed).
* **Hand Content:** Print the sorted hand on a new line in the format: `"Player <x>: [{Card_1}, {Card_2}, ..., {Card_13}]"`.
* **Card Format:** Each card must be represented as `"{<rank>:<suit>}"`.
    * `<rank>`: An integer from `"1"` to `"13"`, corresponding to `"A"` through `"K"` respectively.
    * `<suit>`: The uppercase string of the suit (`"CLUBS"`, `"DIAMONDS"`, `"HEARTS"`, or `"SPADES"`).

    * For example, `"{1:CLUBS}"` represents the Ace of Clubs.

* Within each player's hand, cards must already be sorted by **suit** and then by **rank** before printing.
* The output should clearly indicate each player and list their cards in sorted order.

**Constraints**

* The game always has exactly 4 players.
* The deck contains exactly 52 unique cards, one for each combination of suit and rank.
* Each player must receive exactly 13 cards.
* Each card must appear in exactly one player's hand.

**Example**  
> **Input:** ["Player", "Player", "Player", "Player", "Deck", "Game", "dealAndSortHands"]
[[1], [2], [3], [4], [], [[player1, player2, player3, player4], deck], []]
> **Output:** Expected to see 4 players, each with random cards are printed.
