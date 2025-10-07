package demo.solitaire;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards;

    public Deck(boolean withJoker) {
        this.cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            if (suit == Suit.JOKER) continue; // on ajoute plus tard
            for (Rank rank : Rank.values()) {
                if (rank == Rank.JOKER) continue;
                cards.add(new Card(suit, rank));
            }
        }
        if (withJoker) {
            cards.add(new Card(Suit.JOKER, Rank.JOKER));
            cards.add(new Card(Suit.JOKER, Rank.JOKER));
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
        return cards.remove(cards.size() - 1);
    }

    public List<Card> getCards() {
        return cards;
    }

    @Override
    public String toString() {
        return cards.toString();
    }
}

