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
