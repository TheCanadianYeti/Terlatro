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

        boolean pair= false;
        boolean twoPair = false;
        boolean threeKind = false;
        boolean fullHouse = false;
        for(int n = 1;n >= playedHand.size(); n++){
            if(playedHand.get(n).getRank() == playedHand.get(n-1).getRank())
                pair = true;
        }
        for(int n = 1;n >= playedHand.size(); n++){
            if(playedHand.get(1).getRank() == playedHand.get(2).getRank() 
                && playedHand.get(3).getRank() == playedHand.get(4).getRank())
                twoPair = true;
        }
        for(int n = 1;n >= playedHand.size(); n++){
        if(playedHand.get(1).getRank() == playedHand.get(2).getRank() &&
                playedHand.get(2).getRank() == playedHand.get(3).getRank()){
            threeKind = true;
            }
        }
        for(int n = 1;n >= playedHand.size(); n++){
        if(playedHand.get(1).getRank() == playedHand.get(2).getRank() 
                    && playedHand.get(2).getRank()== playedHand.get(3).getRank() 
                    && playedHand.get(4).getRank() == playedHand.get(5).getRank()){
            fullHouse = true;
            }
        }
        
        //Pair
        if(pair){
        G1.setMult(G1.getMult() + 2);
        G1.setChips(G1.getChips() + 10);
        
        return "Pair";
        }
        
        //Two pair
        else if(twoPair){
        G1.setMult(G1.getMult() + 2);
        G1.setChips(G1.getChips() + 20);
        
        return "Two-Pair";
        
        }
        //Three of a kind
        else if(threeKind){
        System.out.println("Three of a Kind");
        G1.setMult(G1.getMult() + 3);
        G1.setChips(G1.getChips() + 30);
        
        return "Three of a Kind";
        }
        
        if(playedHand.size()==5){
        
            //Straight
            if(playedHand.get(1).getRank().getDefaultChips() == playedHand.get(2).getRank().getDefaultChips() + 1 &&
                    playedHand.get(2).getRank().getDefaultChips() == playedHand.get(3).getRank().getDefaultChips() + 1 &&
                    playedHand.get(4).getRank().getDefaultChips() < playedHand.get(5).getRank().getDefaultChips() + 1){
            G1.setMult(G1.getMult() + 4);
            G1.setChips(G1.getChips() + 30);   

            return "Straight";
            }
            //Flush
            else if(playedHand.get(1).getSuit() == playedHand.get(2).getSuit() 
                    && playedHand.get(2).getSuit() == playedHand.get(3).getSuit() 
                    && playedHand.get(3).getSuit() == playedHand.get(4).getSuit() 
                    && playedHand.get(4).getSuit() == playedHand.get(5).getSuit()){
            G1.setMult(G1.getMult() + 4);
            G1.setChips(G1.getChips() + 35);   
            return "Flush";
            }
            //Full house
            else if(fullHouse){
            G1.setMult(G1.getMult() + 4);
            G1.setChips(G1.getChips() + 40);   
            return "Full House";
            }
        }
            
        else{
        G1.setMult(G1.getMult() + 1);
        G1.setChips(G1.getChips() + 40);
                
        return "High Card";
                }
        return "";
    }//calcHand

    public int calcHand(ArrayList<PlayingCard> playedHand, Game G1){
        //Adding all values in hand to calculate default sum of default chips
        int sum = 0;
        for(PlayingCard c : playedHand){
        sum +=  c.getRank().getDefaultChips();
        }
        return (int) ((sum + G1.getChips()) * G1.getMult());
        }//calcHand

    //the card values and the jokers 
        public double calcJoker(ArrayList<PlayingCard> playedHand, Game G1){
        JokerCard card = new JokerCard();
        
        //joker
        if(card.getJokerType().equals(card.getJokerType().JOKER)){
            G1.setMult(G1.getMult() + 4);
        }
        
        //greedy joker
        else if(card.getJokerType().equals(card.getJokerType().GREEDY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().DIAMONDS))
                G1.setMult(G1.getMult() + 3);
            }
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                G1.setMult(G1.getMult() + 3);
            }
        }
        //Gluttonous Joker
        else if(card.getJokerType().equals(card.getJokerType().GLUTTONOUS_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().CLUBS))
                 G1.setMult(G1.getMult() + 3);
            }
        }
        //Half Joker
        else if(playedHand.size() < 3){
             G1.setMult(G1.getMult() + 20);
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                 G1.setMult(G1.getMult() + 3);
            }
        }
        //The Duo. If the joker array is < 0 and it's none of the above, it's
        //this one.
        else{
             G1.setMult(G1.getMult() * 0.2);
        }
        
        return G1.getMult();
    }
    @Override
    public String toString(){
        return "deck size: " + cards.size();
    }
}//end class
