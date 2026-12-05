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
    //INTENDEDFUNCTIONALITY PLEASE READ::
    //does a boolean check on the array played hand to check if conditions of
    //card combos have been met 
    //TODO:change set score to set chips 
    //TODO: Make method return string for the name of the combo
    public int getCombo(ArrayList<PlayingCard> playedHand){
        playedHand.sort(Comparator.comparing(PlayingCard::getRank));
//        String cardType = Card.SUIT;
//        String cardRank = Card.Rank;
        
        //Pair
        if( playedHand.get(1).getRank()== playedHand.get(2).getRank()){
        game.setMult(game.getMult() + 2);
        game.setScore(game.getScore() + 10);
        
        return game.getScore();
        }
        //Two pair
        else if(playedHand.get(1).getRank() == playedHand.get(2).getRank() 
                && playedHand.get(3).getRank() == playedHand.get(4).getRank()){
        game.setMult(game.getMult() + 2);
        game.setScore(game.getScore() + 20);
        
        return game.getScore();
        }
        //Three of a kind
        else if(playedHand.get(1).getRank() == playedHand.get(2).getRank() && playedHand.get(2).getRank() == playedHand.get(3).getRank()){
        game.setMult(game.getMult() + 3);
        game.setScore(game.getScore() + 30);
        
        return game.getScore();
    
        }
        //Straight
        //TODO:Fix this 
//        else if(Card c1.RANK < Card c2.RANK < Card c3.RANK < Card c4.RANK < Card c5.RANK){
//        game.setMult(game.getMult() + 4);
//        game.setScore(game.getScore() + 30);   
        
//        return game.getScore();
//        }
        //Flush
        else if(playedHand.get(1).getSuit() == playedHand.get(2).getSuit() 
                && playedHand.get(2).getSuit() == playedHand.get(3).getSuit() 
                && playedHand.get(3).getSuit() == playedHand.get(4).getSuit() 
                && playedHand.get(4).getSuit() == playedHand.get(5).getSuit()){
        game.setMult(game.getMult() + 4);
        game.setScore(game.getScore() + 35);   
        return game.getScore();
        }
        //Full house
        else if(playedHand.get(1).getRank() == playedHand.get(2).getRank() 
                && playedHand.get(2).getRank()== playedHand.get(3).getRank() 
                && playedHand.get(4).getRank() == playedHand.get(5).getRank()){
        game.setMult(game.getMult() + 4);
        game.setScore(game.getScore() + 40);   
        return game.getScore();
        }
            
        else{
        game.setMult(game.getMult() + 1);
        game.setScore(game.getScore() + 40);
                
        return game.getScore();
                }
    }
    //TODO:Make get score method that takes the chips mulit and factors in 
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
