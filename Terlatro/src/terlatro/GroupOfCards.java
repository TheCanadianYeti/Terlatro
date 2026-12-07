/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package terlatro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import terlatro.JokerCard.JokerType;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 * @author Jacob Milando Dec 2026
 */
public class GroupOfCards<T extends Card> {
    //The group of cards, stored in an ArrayList
    private ArrayList<T> cards;
    private int size;//the size of the grouping
    private  boolean DEBUG = false;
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
    /**
     * @author Griffin
     * @returns a standerd 53 card deck
     */
    public static GroupOfCards<PlayingCard> standardDeck(){
        GroupOfCards<PlayingCard> deck = new GroupOfCards<PlayingCard>(52);
        for(PlayingCard.Rank r: PlayingCard.Rank.values()){
            for(PlayingCard.Suit s: PlayingCard.Suit.values()){
                deck.cards.add(new PlayingCard(s, r));
            }
        }
        return deck;
    }
    /**
     * @author Griffin
     * 
     * @param num the amount of cards to be drawn
     * @returns an num amout of card from the cards aray
     */
    public ArrayList<T> drawHand(int num){
        ArrayList<T> d = new ArrayList<T>();
        for(int i = 0; i < num && !cards.isEmpty(); i++){
            d.add(cards.remove(0));
        }
        return d;
    }

    /**
     * @author Jacob
     * @Debuger Griffin
     * 
     * @param playedHand the players selected hand
     * @param G1 the global game used set the Chips and multi
     * @returns the name of the combo 
     */

    public String calcCombo(ArrayList<PlayingCard> playedHand, Game G1){
        playedHand.sort(Comparator.comparing(PlayingCard::getRank));
        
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

    /**
     * @author Jacob
     * @Debuger Griffin
     * 
     * @param playedHand passes in the players selected cards 
     * @param G1 the global game state used update the chips and the multi
     * @param Jokers only here to be passed to calcJoker
     * @returns the score of the hand
     */
    public int calcHand(ArrayList<PlayingCard> playedHand, Game G1, GroupOfCards<JokerCard> Jokers){
        //Adding all values in hand to calculate default sum of default chips
        int sum = 0;

        for(PlayingCard c : playedHand)
            sum +=  c.getRank().getDefaultChips();

        calcJoker(playedHand, G1, Jokers);

        sum += G1.getChips();
        sum *= G1.getMult();

        if(DEBUG){
            System.out.println("Chips: " + G1.getChips());
            System.out.println("Multi: " + G1.getMult()); 
        }
        return sum;
        }//calcHand

        //the card values and the jokers 
        public void calcJoker(ArrayList<PlayingCard> playedHand, Game G1, GroupOfCards<JokerCard> Jokers){

        //joker
        if(Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.JOKER)){
            if(DEBUG)
                System.out.println("JOKER is played");
            G1.setMult(G1.getMult() + 4);

            System.out.println("Joker adds 4 to the multi");
            System.out.println("Mulit: " + G1.getMult());
        }
        
        //Half Joker
        if(playedHand.size() < 3 && Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.HALF_JOKER)){
            G1.setMult(G1.getMult() + 20);
            System.out.println("Half Joker adds 20 to the multi");
            System.out.println("Mulit: " + G1.getMult());
        }
        //The Duo
        if (Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.THE_DUO)){
            for(int n = 0; n < playedHand.size() - 1; n++){
                if(playedHand.get(n).getRank() == playedHand.get(n+1).getRank()){
                    G1.setMult(G1.getMult() * 2);
                }
            }
            System.out.println("Duo Multiplies the multi by 2");
            System.out.println("Mulit: " + G1.getMult());
        }
        //Clear.screen();
        
        //greedy joker
        if(Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.GREEDY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getSuit().equals(PlayingCard.Suit.DIAMONDS)){
                    if(DEBUG)
                        System.out.println("GREEDY_JOKER");
                    G1.setMult(G1.getMult() + 3);
                    System.out.println(c.getName() +  " Adds 3 to the multi");
                    System.out.println("Mulit: " + G1.getMult());
                    Game.wait(1);
                }
            }
        }
        
        //Lusty Joker
        if(Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.LUSTY_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getSuit().equals(PlayingCard.Suit.HEARTS)){
                    if(DEBUG)
                        System.out.println("LUSTY_JOKER");
                    G1.setMult(G1.getMult() + 3);
                    System.out.println(c.getName() +  " Adds 3 to the multi");
                    System.out.println("Mulit: " + G1.getMult());
                    Game.wait(1);
                    //12 AM code
                    //Main.wait(2);
                }
            }
        }
        //Gluttonous Joker
        if(Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.GLUTTONOUS_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getSuit().equals(PlayingCard.Suit.CLUBS)){
                    if(DEBUG)
                        System.out.println("GLUTTONOUS_JOKER");
                    G1.setMult(G1.getMult() + 3);
                    System.out.println(c.getName() +  " Adds 3 to the multi");
                    System.out.println("Mulit: " + G1.getMult());
                    Game.wait(1);
                }
                }
            }
        
        //Wrathful Joker
        if(Jokers.getCards().stream()
            .anyMatch(JokerCard -> JokerCard.getJokerType() == JokerType.WRATHFUL_JOKER)){
            for(PlayingCard c: playedHand){
                if(c.getSuit().equals(PlayingCard.Suit.SPADES)){
                    if(DEBUG)
                        System.out.println("WRATHFUL_JOKER");
                    G1.setMult(G1.getMult() + 3);
                    System.out.println(c.getName() +  " Adds 3 to the multi");
                    System.out.println("Mulit: " + G1.getMult());
                    Game.wait(1);
                }
            }
        }

    }
    @Override
    public String toString(){
        return "deck size: " + cards.size();
    }
}//end class

