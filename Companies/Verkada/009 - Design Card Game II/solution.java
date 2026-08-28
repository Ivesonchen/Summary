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
