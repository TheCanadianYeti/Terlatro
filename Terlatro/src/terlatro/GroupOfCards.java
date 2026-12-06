/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package terlatro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
public class GroupOfCards<T extends Card> {
    //The group of cards, stored in an ArrayList
    private ArrayList<T> cards;
    private int size;//the size of the grouping
    private int handChips;
    private int handMult;
    
    //i think you coud do this with generics so that we could type cast the 
    //arraylist to one of cards children  children but i dont know how 
    public GroupOfCards(int size) {
        this.size = size;
        cards = new ArrayList<T>();
    }
    /**
     * A method that will get the group of cards as an ArrayList
     *
     * @return the group of cards.
     */
    public ArrayList<T> getCards() {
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
    public static GroupOfCards<PlayingCard> standardDeck(){
        GroupOfCards<PlayingCard> deck = new GroupOfCards<PlayingCard>(52);
        for(PlayingCard.Rank r: PlayingCard.Rank.values()){
            for(PlayingCard.Suit s: PlayingCard.Suit.values()){
                deck.cards.add(new PlayingCard(s, r));
            }
        }
        return deck;
    }
    public ArrayList<T> drawHand(int num){
        ArrayList<T> d = new ArrayList<T>();
        for(int i = 0; num > i; i++){
            d.add(cards.get(i));
            cards.remove(i);
        }
        return d;
    }


    public String calcCombo(ArrayList<PlayingCard> playedHand, Game G1){
        playedHand.sort(Comparator.comparing(PlayingCard::getRank));
//      String cardType = Card.SUIT;
//      String cardRank = Card.Rank;

//        int n;
//        for(n = 0; cardCount <=5; n++){
//          playedHand.get(n).getRank();
//        }
        
        
        boolean pair= false;
        boolean twoPair = false;
        boolean threeKind = false;
        boolean straight = false;
        boolean flush = false;
        boolean fullHouse = false;
        String value = "";
        int pairCount = 0;
        int threeCount = 0;

        
        
        
        for (int n = 1; n < playedHand.size(); n++) {
            if (playedHand.get(n).getRank() == playedHand.get(n - 1).getRank()) {
                pairCount++;
                n++;
            }
        }
            //OK
            if (pairCount == 1){
                pair = true;
            }
            //OK
            if (pairCount >= 2) {
                twoPair = true;
            }
            //OK
            for(int n = 2;n <= playedHand.size() - 1; n++){
                if(playedHand.get(n).getRank() == playedHand.get(n-1).getRank() &&
                    playedHand.get(n-1).getRank() == playedHand.get(n-2).getRank()){
                threeKind = true;
                threeCount++;
                n++;
            }
        }
        //5-card combos
        if (playedHand.size() == 5) {
        
        //fullHouse OK
            boolean threeTwo = playedHand.get(0).getRank() == playedHand.get(2).getRank() &&
                playedHand.get(3).getRank() == playedHand.get(4).getRank(); 

            boolean twoThree = playedHand.get(0).getRank() == playedHand.get(1).getRank() && 
                playedHand.get(2).getRank() == playedHand.get(4).getRank();   

            if (threeTwo || twoThree) {
                fullHouse = true;
            }

            //Straight OK
            if(playedHand.get(0).getRank().ordinal() == playedHand.get(1).getRank().ordinal()-1  &&
                        playedHand.get(1).getRank().ordinal() == playedHand.get(2).getRank().ordinal() -1 &&
                        playedHand.get(2).getRank().ordinal()== playedHand.get(3).getRank().ordinal() -1 &&
                        playedHand.get(3).getRank().ordinal()== playedHand.get(4).getRank().ordinal() -1){
                straight = true;
            }
        
            //OK
            if(playedHand.get(0).getSuit() == playedHand.get(1).getSuit() 
                        && playedHand.get(1).getSuit() == playedHand.get(2).getSuit() 
                        && playedHand.get(2).getSuit() == playedHand.get(3).getSuit() 
                        && playedHand.get(3).getSuit() == playedHand.get(4).getSuit()){
                flush = true;
            }
        }//5 card combos

        
        
            //Full house
            if(fullHouse){
                pairCount = 0;
                threeCount = 0;
            G1.setMult(4);
            G1.setChips(40);
            value = "Full House";
            return value;
            }

            

            //Straight
            else if(straight){
            G1.setMult(4);
            G1.setChips(30);
            value = "Straight";
            }
            
            //Flush
            else if(flush){
            G1.setMult( 4);
            G1.setChips( 35);   
            value = "Flush";
            }
            
            
        //Three of a kind
        else if(threeKind){
        G1.setMult(3);
        G1.setChips( 30);        
        value = "Three of a Kind";
        return value;
        }
            
        //Pair
        else if(pair){
        G1.setMult(2);
        G1.setChips(10);
        
        value = "Pair";
        }
        
        
        //Two pair
        else if(twoPair){
        G1.setMult(2);
        G1.setChips(20);        
        value = "Two-Pair";
        }
        
        else if(!pair && !twoPair && !threeKind && !flush && !straight && !fullHouse){
            G1.setMult(1);
            G1.setChips(5);
            value="High Card";
            
            }
        return value;
    
    }//calcCombo


    public int calcHand(ArrayList<PlayingCard> playedHand, Game G1){
        //Adding all values in hand to calculate default sum of default chips
        int sum = 0;
        ArrayList<JokerCard> jokers = new ArrayList<JokerCard>();

        for(PlayingCard c : playedHand){

                sum +=  c.getRank().getDefaultChips();
                sum += calcCombo(playedHand, G1);
            
                if(!jokers.isEmpty()){
                sum +=  c.getRank().getDefaultChips();
                sum += calcJoker(playedHand, G1);
        }
    }
        
        //calcJoker(playedHand, G1);

        return sum;
        }//calcHand

    // //the card values and the jokers 
        public int calcJoker(ArrayList<PlayingCard> playedHand, Game G1){
        JokerCard card = new JokerCard();
        
        //joker
        if(card.getJokerType().equals(card.getJokerType().JOKER)){
            G1.setMult(4);
        }
        
        //greedy joker
        else if(card.getJokerType().equals(card.getJokerType().GREEDY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().DIAMONDS))
                    G1.setMult(3);
                }
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                G1.setMult(3);
            }
        }
        //Gluttonous Joker
        else if(card.getJokerType().equals(card.getJokerType().GLUTTONOUS_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().CLUBS))
                    G1.setMult(3);
                }
            }
        //Half Joker
        else if(playedHand.size() < 3){
            G1.setMult(20);
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                    G1.setMult(3);
            }
        }
        //The Duo
        else if (card.getJokerType().equals(card.getJokerType().THE_DUO)){
            for(int n = 1;n >= playedHand.size(); n++){
                if(playedHand.get(n).getRank() == playedHand.get(n+1).getRank()){
                    G1.setMult(G1.getMult() * 1.2);
                }
            }
        }
        return (int) G1.getChips();
    }
    @Override
    public String toString(){
        return "deck size: " + cards.size();
    }
}//end class

