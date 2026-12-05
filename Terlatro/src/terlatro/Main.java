/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package terlatro;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
/**
 *
 * @author Marcus
 */
public class Main {
    
    public static void main(String[] args) {
        
        /*
        //Refer to the FullscreenLauncher.java file for details. 
        i didnt make it, found it online. - Marcus Podnar
        */
        if (FullscreenLauncher.relaunchIfNeeded(args, Main.class)) {
            return;
        }
        
        Game G1 = new Game("talatro");
        GroupOfCards Jokers = new GroupOfCards(6);
        GroupOfCards CardDeck = GroupOfCards.standardDeck();
        CardDeck.shuffle();
        GroupOfCards Hand = new GroupOfCards(8);
        Blind smallBlind = Blind.createSmallBlind(1);
        Scanner scan = new Scanner(System.in);
        
        int hands = 4;
        int discards = 4; 
        Hand.getCards().addAll(CardDeck.drawHand(8));
        while(G1.getScore() < smallBlind.getTargetScore() || hands <= 0){
            System.out.println("Score: " + G1.getScore());
            System.out.println(smallBlind.getName() + " " + smallBlind.getTargetScore());
            System.out.println("");
            
            System.out.println("Jokers:");
            if(Jokers.getCards().isEmpty())
                System.out.println("no Jokers");
            else{
                for(Card j: Jokers.getCards()){
                    System.out.print(j.getName() + j.getDescription());
                }
            }
            System.out.println("");
            
            System.out.println("Hand:");
            for(Card h: Hand.getCards()){
                System.out.print(h.getName() + ", ");
            }
            System.out.println("\n------------------");
            //i dont love doing one of these but i cant think of a better way --Griffin 
            String selection[];
            while(true){
                System.out.println("select five of your cards by entering their position seprated by a coma");
                selection = scan.nextLine().split("\\s*,\\s*");
                boolean numGreaterThan8 = false;
                boolean nonNumInArray = false;
                try {
                    for(String s: selection){
                    if(Integer.parseInt(s) > 8)
                        numGreaterThan8 = true;
                    }
                } catch (Exception e) {
                    nonNumInArray = true;
                }
                if(selection.length > 5)
                    System.out.println("ivalid input, enter less then 5 cards");
                else if(numGreaterThan8)
                    System.out.println("ivalid input, hand only has 8 cards");
                else if(nonNumInArray)
                    System.out.println("ivalid input, all inputs must be intagers");
                else
                    break;
            }
            for(String s: selection)
                System.out.println(s);
            //converts the user input arry to an GroupOfCards representing their input
            GroupOfCards select = new GroupOfCards(selection.length);
            System.out.println("\nyou selected:");
            for(int i = 0; i < selection.length; i++){
                select.getCards().add(Hand.getCards().get( Integer.parseInt(selection[i]) - 1));
                System.out.println(select.getCards().get(i).getName() + ", ");
            }
            Hand.getCards().removeAll(select.getCards());
            //call the detreman combo method 
            System.out.println("\n this combo is " );
            //call combo.chips
            System.out.println("Chips: ");
            //call combo.muti 
            System.out.println("Multi: "); 
            System.out.println("what do you want to do(1=play, 2=discard, 3=cancel)");
            int sel = -1;
            boolean con = true;
            while (con) {
                try {
                    sel = scan.nextInt();
                    if(sel > 3)
                        System.out.println("invalid input, enter a number less then 4");
                    else
                        con = false;
                } catch (Exception e) {
                    System.out.println("invalid input, enter a number");
                } 
            }


            scan.nextLine();
            if(sel == 1){
                //call hand.getScore
                System.out.println("selection scores: ");
                hands--;
                //TODO:loop throue adding the scored points to the total one by one
            }
            else if(sel == 2){
                System.out.println("selection is discarded");
                discards--;
            }
            else if(sel == 3){
                Hand.getCards().addAll(select.getCards());
                continue;
            }
            //waits some time to let the user see their score 
            //maby add to the play if to stop before the add anmation 
            try {
                TimeUnit.SECONDS.sleep(3); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            select.getCards().clear();
            //repopulate hand 
            Hand.getCards().addAll(CardDeck.drawHand(8 - Hand.getCards().size()));
            Clear.screen();
        }
    }
}