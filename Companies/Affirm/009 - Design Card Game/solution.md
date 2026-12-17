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

## 推荐算法

**不放回地抽牌，按轮累计胜场**

随机下标只在当前剩下的牌中选择。甲抽到牌后立即移除，乙才不可能在同一轮抽到相同的牌。只需保存剩余牌和两人的分数，不需要回放前面的轮次。

固定 52 张牌时开销有界。推广到 n 张牌，数组列表按值删除需要查找并移动元素，总时间 O(n²)，空间 O(n)。

## 伪代码

```text
把 0 到 51 放入牌堆，双方得分清零
只要牌堆还有牌：
    为 A 随机选一张剩余牌并移除
    再为 B 从缩小的牌堆中随机选一张并移除
    两张牌中较大的一方得一分
比较最终分数，返回 A、B 或 TIE
```

## Solution

```java
import java.util.*;

class CardGames {
    int score1;
    int score2;
    List<Integer> deck;
    Random random;

    public CardGames() {
        this.score1 = 0;
        this.score2 = 0;
        this.deck = new ArrayList<>();
        for (int i = 0; i < 52; i++) {
            deck.add(i);
        }
        this.random = new Random();
    }

    public int randomTake() {
        int index = random.nextInt(deck.size());
        return deck.get(index);
    }

    public void remove(int card) {
        deck.remove(Integer.valueOf(card));
    }

    public void draw() {
        int card1 = randomTake();
        remove(card1);
        int card2 = randomTake();
        remove(card2);

        if (card1 > card2) {
            score1++;
        } else if (card1 < card2) {
            score2++;
        }
    }

    public String drawAndCompare() {
        // play game until no card
        while (!deck.isEmpty()) {
            draw();
        }

        // decide winner
        if (score1 > score2) {
            return "A";
        } else if (score1 < score2) {
            return "B";
        } else {
            return "TIE";
        }
    }
}

public class Solution {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            CardGames game = new CardGames();
            String res = game.drawAndCompare();
            System.out.println("======== Test " + i + " =======");
            System.out.println("Player A's score: " + game.score1 + ", palyer B's score: " + game.score2);
            System.out.println("The result is: " + res);
        }
    }
}
```
