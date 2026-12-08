/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package terlatro;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/**
 * The class that models your game. You should create a more specific child of this class and instantiate the methods
 * given.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
public class Game {

    private final String name;//the title of the game
    private ArrayList<Player> players;// the players of the game
    private int score; 
    private double mult;
    private double chips;
    private int money;

    public Game(String name) {
        this.name = name;
        players = new ArrayList<Player>();
    }
    
    public int getScore(){
        return score;
    }
    public double getMult(){
        return mult;
    }
    
    public void setScore(int score) {
        this.score = score;
    }
    public void setMult(double mult) {
        this.mult = mult;
    }
    
    public void setChips(double chips) {
        this.chips = chips;
    }
    public double getChips() {
        return chips;
    }
    
    public void setMoney(int money){
        this.money = money;
    }
    public int getMoney(){
        return money;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the players of this game
     */
    public ArrayList<Player> getPlayers() {
        return players;
    }

    /**
     * @param players the players of this game
     */
    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public static void wait(int sec){
        try {
            TimeUnit.SECONDS.sleep(sec); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void wait(double sec){
        try {

            long milsec = (long) (sec * 100);
            Thread.sleep(milsec);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    /**
     * Play the game. This might be one method or many method calls depending on your game.
     */
    public void play(){
        System.out.println("Score: " + getScore());
        System.out.println("Mult: " + getMult() + "\n");
        
        System.out.println("Jokers: "); //!!NOT FULLY IMPLEMENTED!!
        System.out.println("Hand: "); //!!NOT FULLY IMPLEMENTED!!
        System.out.println("-----------------------------");
        //inp.nextLine("Type what cards you want to select from your hand."); //Needs a variable assigned to.
        
    }
    
    /**
     * When the game is over, use this method to declare and display a winning player.
     */
    public void declareWinner(){
    }    
}//end class
    
