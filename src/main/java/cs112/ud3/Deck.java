package cs112.ud3;

import java.util.Arrays;
import java.util.Collections;

/** Holds a standard deck and deals each card once. */
public class Deck {
    private final Card[] cards = new Card[52];
    private int nextCard;

    /** Builds a deck with all four suits and shuffles it. */
    public Deck() {
        char[] suits = {Card.HEART, Card.DIAMOND, Card.CLUB, Card.SPADE};
        int index = 0;
        for (char suit : suits) {
            for (int value = 1; value <= 13; value++) {
                cards[index] = new Card(value, suit);
                index++;
            }
        }
        Collections.shuffle(Arrays.asList(cards));
    }

    /** Returns the number of cards still available to deal. */
    public int getRemainingCards() {
        return cards.length - nextCard;
    }

    /** Deals the next card, or returns null when the deck is empty. */
    public Card dealCard() {
        if (nextCard == cards.length) {
            return null;
        }

        Card card = cards[nextCard];
        nextCard++;
        return card;
    }
}
