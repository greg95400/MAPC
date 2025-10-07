package demo.solitaire;

public enum Suit {
    HEARTS(Color.RED),
    DIAMONDS(Color.RED),
    CLUBS(Color.BLACK),
    SPADES(Color.BLACK),
    JOKER(Color.NONE); // spécial

    private final Color color;

    Suit(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
