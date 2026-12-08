package terlatro;

/**
 * Concrete child class representing a standard playing card in Balatro.
 * Tracks suit, rank, and chip scoring value.
 *
 * @author Marcus Podnar
 * @author Jacob Milando
 */
public class PlayingCard extends Card {

    public enum Suit {
        SPADES, HEARTS, CLUBS, DIAMONDS
    }

    public enum Rank {
        TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6),
        SEVEN(7), EIGHT(8), NINE(9), TEN(10),
        JACK(10), QUEEN(10), KING(10), ACE(11);

        private final int defaultChips;

        Rank(int defaultChips) {
            this.defaultChips = defaultChips;
        }

        public int getDefaultChips() {
            return defaultChips;
        }
    }

    private Suit suit;
    private Rank rank;
    private int chips;

    public PlayingCard(Suit suit, Rank rank) {
        this(suit, rank, null);
    }

    public PlayingCard(Suit suit, Rank rank, String artFilePath) {
        super(rank + " of " + suit, "Scores " + rank.getDefaultChips() + " chips when played.", 1, artFilePath);
        this.suit = suit;
        this.rank = rank;
        this.chips = rank.getDefaultChips();
    }

    public Suit getSuit() {
        return suit;
    }

    public void setSuit(Suit suit) {
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
        this.chips = rank.getDefaultChips();
    }

    public int getChips() {
        return chips;
    }

    public void setChips(int chips) {
        this.chips = Math.max(0, chips);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        PlayingCard other = (PlayingCard) obj;
        return chips == other.chips && suit == other.suit && rank == other.rank;
    }
    /**
     * @author Jacob
     * 
     * @param hand the players slected cards to play
     * @returns the Top of a card
     */
    public String top(GroupOfCards<PlayingCard> hand){
        String value = "";
        for(int n = 0;n <= hand.getCards().size() -1; n++){
            if(hand.getCards().get(n).getRank().ordinal() == 0){
                value+=" ║2    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 1){
                value+=" ║3    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank() == Rank.FOUR){
                value+=" ║4    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 3){
                value+=" ║5    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 4){
                value+=" ║6    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 5){
                value+=" ║7    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 6){
                value+=" ║8    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 7){
                value+=" ║9    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 8){
                value+=" ║10   ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 9){
                value+=" ║J    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 10){
                value+=" ║Q    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 11){
                value+=" ║K    ║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 12){
                value+=" ║A    ║";//4 LINES BETWEEN ║AND ║
            }

            }
            return value;
        }
    /**
     * @author Jacob
     * 
     * @param hand the players selected cards to play
     * @returns the middle of the card
     */
    public String mid(GroupOfCards<PlayingCard> hand) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        String value = ""; //Value to ensure that all of the cards are on the same line
        for (PlayingCard c : hand.getCards()) {
            if (c.getSuit().equals(PlayingCard.Suit.DIAMONDS)) {
                value += " ║  \u2666  ║";
            } else if (c.getSuit().equals(PlayingCard.Suit.HEARTS)) {
                value += " ║  \u2665  ║";
            } else if (c.getSuit().equals(PlayingCard.Suit.SPADES)) {
                value += " ║  \u2660  ║";
            } else if (c.getSuit().equals(PlayingCard.Suit.CLUBS)) {
                value += " ║  \u2663  ║";
            }
        }
        return value;
    }
    /**
     * @author Jacob
     * 
     * @param hand the players selected cards to play
     * @returns the Bottem of the card
     */
    public String bot(GroupOfCards<PlayingCard> hand){
        String value = "";
        for(int n = 0;n <= hand.getCards().size() -1; n++){
            if(hand.getCards().get(n).getRank().ordinal() == 0){
                value +=" ║    2║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 1){
                value+=" ║    3║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 2){
                value+=" ║    4║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 3){
                value+=" ║    5║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 4){
                value+=" ║    6║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 5){
                value+=" ║    7║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 6){
                value+=" ║    8║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 7){
                value+=" ║    9║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 8){
                value+=" ║   10║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 9){
                value+=" ║    J║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 10){
                value+=" ║    Q║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 11){
                value+=" ║    K║";//4 LINES BETWEEN ║AND ║
            }
            else if(hand.getCards().get(n).getRank().ordinal() == 12){
                value+=" ║    A║";//4 LINES BETWEEN ║AND ║
            }

            }
            return value;
        }


    @Override
    public String toString() {
        return getName() + " (+" + chips + " Chips, Cost: $" + getCost() + ")";
    }
}