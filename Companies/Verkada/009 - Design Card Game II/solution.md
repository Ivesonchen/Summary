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

## 推荐算法

**洗牌后循环发给四人，再按花色和点数整理各自手牌**

每发一张就换下一位玩家，52 张牌正好走完 13 轮。每个位置只发一次，既不会漏牌也不会重发。整理时花色是第一排序条件，同花色内才看点数，A 排在 2 之前。

牌数和人数固定，时间、空间均为 O(1)。若推广到 n 张牌和四人，洗牌、发牌时间 O(n)，手牌排序总时间 O(n log n)，空间 O(n)。

## 伪代码

```text
将四种花色与每种 13 个点数组成一副牌，随机打乱
按玩家 1、2、3、4 的顺序循环分配下一张牌，直到发完
依次给每名玩家换上分到的 13 张牌
    先按 CLUBS、DIAMONDS、HEARTS、SPADES 排序，同花色再按 A 到 K 排序
    打印「Player x: 13 cards」，x 为从 1 开始的玩家序号
    把每张牌写成 {点数:花色}，点数用 1 到 13，花色用大写
    另起一行打印「Player x: [手牌列表]」，各牌间用逗号和空格分隔
```

## Solution

```java
import java.util.*;

enum Suit {
    CLUBS, DIAMONDS, HEARTS, SPADES
}

enum Rank {
    A, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, J, Q, K;

    public int getValue() {
        switch (this) {
        case A:
            return 1;
        case TWO:
            return 2;
        case THREE:
            return 3;
        case FOUR:
            return 4;
        case FIVE:
            return 5;
        case SIX:
            return 6;
        case SEVEN:
            return 7;
        case EIGHT:
            return 8;
        case NINE:
            return 9;
        case TEN:
            return 10;
        case J:
            return 11;
        case Q:
            return 12;
        case K:
            return 13;
        default:
            return 0;
        }
    }
}

class Card {
    Suit suit;
    Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "{" + rank.getValue() + ":" + suit + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Card card = (Card) o;
        return suit == card.suit && rank == card.rank;
    }

    @Override
    public int hashCode() {
        return 31 * suit.hashCode() + rank.hashCode();
    }
}

class Deck {
    List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public List<List<Card>> deal(int playerCount) {
        List<List<Card>> hands = new ArrayList<>();
        for (int i = 0; i < playerCount; i++) {
            hands.add(new ArrayList<>());
        }

        int cardIndex = 0;
        while (cardIndex < cards.size()) {
            for (int i = 0; i < playerCount && cardIndex < cards.size(); i++) {
                hands.get(i).add(cards.get(cardIndex));
                cardIndex++;
            }
        }

        return hands;
    }
}

class Player {
    public int id;
    public List<Card> hand;

    public Player(int id) {
        this.id = id;
        this.hand = new ArrayList<>();
    }

    public void sortHand() {
        hand.sort(Comparator.comparing((Card c) -> c.suit).thenComparing(c -> c.rank.getValue()));
    }

    public Card playCard(Card starter, boolean mustFollowSuit) {
        if (hand.isEmpty()) {
            return null;
        }

        if (starter == null || !mustFollowSuit) {
            return hand.remove(0);
        }

        // Try to follow suit
        Suit starterSuit = starter.suit;
        for (int i = 0; i < hand.size(); i++) {
            if (hand.get(i).suit == starterSuit) {
                return hand.remove(i);
            }
        }

        // Can't follow suit, play a card
        return hand.remove(0);
    }

    @Override
    public String toString() {
        return "Player " + id;
    }
}

public class Game {
    List<Player> players;
    Deck deck;

    public Game(List<Player> players, Deck deck) {
        this.players = players;
        this.deck = deck;
    }

    public void dealAndSortHands() {
        deck.shuffle();
        int playerCount = players.size();
        List<List<Card>> hands = deck.deal(playerCount);

        for (int i = 0; i < playerCount; i++) {
            players.get(i).hand = hands.get(i);
            players.get(i).sortHand();
            System.out.println("Player " + (i + 1) + ": " + players.get(i).hand.size() + " cards");
            System.out.println("Player " + (i + 1) + ": " + players.get(i).hand);
        }
    }

    public static void main(String[] args) {
        Player player1 = new Player(1);
        Player player2 = new Player(2);
        Player player3 = new Player(3);
        Player player4 = new Player(4);

        List<Player> players = Arrays.asList(player1, player2, player3, player4);
        Deck deck = new Deck();
        Game game = new Game(players, deck);

        game.dealAndSortHands(); // Expected: 4 players each with random cards are printed
    }
}
```
