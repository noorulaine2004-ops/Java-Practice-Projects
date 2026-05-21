public class CardDeck {
    enum Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES;
        public char symbol() {
            return switch (this) {
                case HEARTS -> '♥';
                case DIAMONDS -> '♦';
                case CLUBS -> '♣';
                case SPADES -> '♠';
            };
        }
        public boolean isRed() {
            return this == HEARTS || this == DIAMONDS;
        }
    }
    enum Rank {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN,EIGHT, NINE, TEN, JACK, QUEEN, KING;
        public int value() {
            return switch (this) {
                case ACE -> 1;
                case TWO -> 2;
                case THREE -> 3;
                case FOUR -> 4;
                case FIVE -> 5;
                case SIX -> 6;
                case SEVEN -> 7;
                case EIGHT -> 8;
                case NINE -> 9;
                case TEN, JACK, QUEEN, KING -> 10;
            };
        }
    }
    public static void main(String[] args) {
        for (Suit suit : Suit.values()) {
            System.out.println(suit + " " + suit.symbol() +(suit.isRed() ? " (Red)" : " (Black)"));
            for (Rank rank : Rank.values()) {
                System.out.println(rank + " of " + suit +" -> value: " + rank.value());
            }
        }
    }
}