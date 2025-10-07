package demo.solitaire;

import java.util.ArrayList;
import java.util.List;

public class MultiDeck {
    private final List<Deck> decks;

    // Constructeur normal
    public MultiDeck(int numberOfDecks, boolean withJoker) {
        this.decks = new ArrayList<>();
        for (int i = 0; i < numberOfDecks; i++) {
            decks.add(new Deck(withJoker));
        }
    }

    // Constructeur par recopie superficielle
    public MultiDeck(MultiDeck other) {
        this.decks = new ArrayList<>(other.decks); // shallow copy
    }

    // Constructeur par recopie profonde
    public static MultiDeck deepCopy(MultiDeck other) {
        MultiDeck copy = new MultiDeck(0, false);
        for (Deck d : other.decks) {
            Deck newDeck = new Deck(false);
            newDeck.getCards().addAll(d.getCards()); // recrée la liste
            copy.decks.add(newDeck);
        }
        return copy;
    }

    public List<Deck> getDecks() {
        return decks;
    }

    @Override
    public String toString() {
        return decks.toString();
    }
}
