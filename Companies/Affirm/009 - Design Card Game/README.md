# Design Card Game

| Field | Value |
| --- | --- |
| Company | Affirm |
| Difficulty | MEDIUM |
| Topics | DESIGN |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/affirm/coding-questions/67841e26d0faf7ec64cc3adc/practice?questionId=67842117d0faf7ec64cc3add |

## Problem

Create a simulation of a card game. The game involves a deck of unique cards represented by integers.  Assume there are only 2 players "A" and "B", and a deck of 52 unique cards (numbered from 0 to 51). Players "A" and "B" take turns drawing cards **randomly** from the deck. After each draw, the players compare their cards:

- If Player A's card is higher, Player A earns 1 point.
- If Player B's card is higher, Player B earns 1 point.

The game continues until all cards have been drawn and compared. The player with the higher score wins the game. If scores are tied at the end, return "TIE". **Note that your solution should simulate the entire drawing process.**

Implement the `CardGames` class:

- `CardGames()`: Initializes the card game.  
- `String drawAndCompare()`: Players take turns drawing and comparing card values until all cards are drawn. Returns the winner or "TIE" if the scores are equal.

**Constraints:**
- Only two players, A and B.
- Only 52 unique cards, from 0 to 51.
- Each card is exactly the same except for the number.
- The total score of two players is always 52 / 2 = 26.

**Example**
> **Input:** 
> ["CardGames", "drawAndCompare"]
> [[], []]
>
> **Output:** 
> [null, "A"]
>
> **Explanation:**
> - `CardGames game = CardGame();`
>- `game.drawAndCompare();` // Return "A", "B" or "TIE". The drawing process looks like this:
>    - 1st round, A and B draw cards and compare, 50 cards left
>    -  2nd round, A and B draw cards and compare, 48 cards left
>    - 3rd round, A and B draw cards and compare, 46 cards left
>    - ... ...
>    -  25th round, A and B draw cards and compare, 2 cards left
>    -  26th round, A and B draw cards and compare, 0 cards left
>    - At the end of the game, compare the scores of Player A and Player B. For example, if Player A has a final score of 17 and Player B has 9, Player A is the winner.
