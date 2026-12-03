/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package terlatro;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
public class GroupOfCards {

    //The group of cards, stored in an ArrayList
    private ArrayList<Card> cards;
    private int size;//the size of the grouping

    public GroupOfCards(int size) {
        this.size = size;
        cards = new ArrayList<Card>();
    }

    /**
     * A method that will get the group of cards as an ArrayList
     *
     * @return the group of cards.
     */
    public ArrayList<Card> getCards() {
        return cards;
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * @return the size of the group of cards
     */
    public int getSize() {
        return size;
    }

    /**
     * @param size the max size for the group of cards
     */
    public void setSize(int size) {
        this.size = size;
    }
    //
    public static GroupOfCards standardDeck(){
        GroupOfCards deck = new GroupOfCards(52);
        for(PlayingCard.Rank r: PlayingCard.Rank.values()){
            for(PlayingCard.Suit s: PlayingCard.Suit.values()){
                deck.cards.add(new PlayingCard(s, r));
            }
        }
        return deck;
    }
    public ArrayList<Card> drawHand(int num){
        ArrayList<Card> d = new ArrayList<Card>();
        for(int i = 0; num > i; i++){
            d.add(cards.get(i));
            cards.remove(i);
        }
        return d;
    }
}//end class
