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
public class GroupOfCards {
    Game game = new Game("game"); 
    //The group of cards, stored in an ArrayList
    private ArrayList<Card> cards;
    private int size;//the size of the grouping
    
    //i think you coud do this with generics so that we could type cast the 
    //arraylist to one of cards children  children but i dont know how 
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
      public String calcCombo(ArrayList<PlayingCard> playedHand){
        playedHand.sort(Comparator.comparing(PlayingCard::getRank));

        boolean pair= false;
        boolean twoPair = false;
        boolean threeKind = false;
        boolean straight = false;
        boolean flush = false;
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
        game.setMult(game.getMult() + 2);
        game.setChips(game.getChips() + 10);
        
        return "Pair";
        }
        
        //Two pair
        else if(twoPair){
        game.setMult(game.getMult() + 2);
        game.setChips(game.getChips() + 20);
        
        return "Two-Pair";
        
        }
        //Three of a kind
        else if(threeKind){
        System.out.println("Three of a Kind");
        game.setMult(game.getMult() + 3);
        game.setChips(game.getChips() + 30);
        
        return "Three of a Kind";
        }
        
        if(playedHand.size()==5){
        
            //Straight
            if(playedHand.get(1).getRank().getDefaultChips() == playedHand.get(2).getRank().getDefaultChips() + 1 &&
                    playedHand.get(2).getRank().getDefaultChips() == playedHand.get(3).getRank().getDefaultChips() + 1 &&
                    playedHand.get(4).getRank().getDefaultChips() < playedHand.get(5).getRank().getDefaultChips() + 1){
            game.setMult(game.getMult() + 4);
            game.setChips(game.getChips() + 30);   

            return "Straight";
            }
            //Flush
            else if(playedHand.get(1).getSuit() == playedHand.get(2).getSuit() 
                    && playedHand.get(2).getSuit() == playedHand.get(3).getSuit() 
                    && playedHand.get(3).getSuit() == playedHand.get(4).getSuit() 
                    && playedHand.get(4).getSuit() == playedHand.get(5).getSuit()){
            game.setMult(game.getMult() + 4);
            game.setChips(game.getChips() + 35);   
            return "Flush";
            }
            //Full house
            else if(fullHouse){
            game.setMult(game.getMult() + 4);
            game.setChips(game.getChips() + 40);   
            return "Full House";
            }
        }
            
        else{
        game.setMult(game.getMult() + 1);
        game.setChips(game.getChips() + 40);
                
        return "High Card";
                }
        return "";
    }//calcHand

    public double calcHand(ArrayList<PlayingCard> playedHand){
        //Adding all values in hand to calculate default sum of default chips
        int sum = 0;
        for(PlayingCard c : playedHand){
        sum +=  c.getRank().getDefaultChips();
        }
        return (sum + game.getChips()) * game.getMult();
        }//calcHand
    //the card values and the jokers 
        public double calcJoker(ArrayList<PlayingCard> playedHand){
        JokerCard card = new JokerCard();
        
        //joker
        if(card.getJokerType().equals(card.getJokerType().JOKER)){
            game.setMult(game.getMult() + 4);
        }
        
        //greedy joker
        else if(card.getJokerType().equals(card.getJokerType().GREEDY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().DIAMONDS))
                game.setMult(game.getMult() + 3);
            }
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                game.setMult(game.getMult() + 3);
            }
        }
        //Gluttonous Joker
        else if(card.getJokerType().equals(card.getJokerType().GLUTTONOUS_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().CLUBS))
                 game.setMult(game.getMult() + 3);
            }
        }
        //Half Joker
        else if(playedHand.size() < 3){
             game.setMult(game.getMult() + 20);
        }
        
        //Lusty Joker
        else if(card.getJokerType().equals(card.getJokerType().LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getRank().equals(c.getSuit().HEARTS))
                 game.setMult(game.getMult() + 3);
            }
        }
        //The Duo. If the joker array is < 0 and it's none of the above, it's
        //this one.
        else{
             game.setMult(game.getMult() * 0.2);
        }
        
        return game.getMult();
    }
    @Override
    public String toString(){
        return "deck size: " + cards.size();
    }
}//end class
