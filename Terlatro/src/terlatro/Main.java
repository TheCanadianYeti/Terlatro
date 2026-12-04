/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package terlatro;
import java.util.Scanner;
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
        
        Card card = new PlayingCard(PlayingCard.Suit.SPADES, PlayingCard.Rank.ACE);
        Card joker = new JokerCard(JokerCard.JokerType.JOKER);

        /*System.out.println(card);
        System.out.println(joker);

        // Blind and Boss Blind tests
        System.out.println("\n--- Blind Tests ---");
        Blind smallBlind = Blind.createSmallBlind(1);
        BossBlind bossBlind = new BossBlind(BossBlind.BossType.THE_CLUB, 1);
        PlayingCard clubCard = new PlayingCard(PlayingCard.Suit.CLUBS, PlayingCard.Rank.KING);

        System.out.println(smallBlind);
        System.out.println(bossBlind);

        if (card instanceof PlayingCard) {
            System.out.println("Is " + card.getName() + " debuffed by " + bossBlind.getName() + "? "
                    + bossBlind.isCardDebuffed((PlayingCard) card));
        }
        System.out.println("Is " + clubCard.getName() + " debuffed by " + bossBlind.getName() + "? "
                + bossBlind.isCardDebuffed(clubCard));
        System.out.println("Small Blind beaten with 350 chips? " + smallBlind.isBeaten(350));

        // GroupOfCards test (demonstrates null cards list)
        System.out.println("\n--- Deck Test ---");
        GroupOfCards deck = new GroupOfCards(52);
        deck.standardDeck();*/
        
        Game G1 = new Game("talatro");
        GroupOfCards Jokers = new GroupOfCards(6);
        GroupOfCards CardDeck = GroupOfCards.standardDeck();
        CardDeck.shuffle();
        GroupOfCards Hand = new GroupOfCards(8);
        Hand.getCards().addAll(CardDeck.drawHand(8));
        Blind smallBlind = Blind.createSmallBlind(1);
        Scanner scan = new Scanner(System.in);
        
        while(G1.getScore() < smallBlind.getTargetScore()){
            System.out.println("Score: " + G1.getScore());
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
            System.out.println("select your cards by entering their position seprated by a coma");
            //TODO: prevent the user from entering more then five or invalid numbers or non numbmbers
            String selection[] = scan.nextLine().split("\\s*,\\s*");
            //while()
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
            //TODO: prevent the user from inputing a to big number or a non number
            int sel = scan.nextInt();
            scan.nextLine();
            if(sel == 1)
            //call hand.getScore
                System.out.println("selection scores: ");
            //TODO:loop throue adding the scored points to the total one by one
            else if(sel == 2)
                System.out.println("selection is discarded");
            else if(sel == 3)
                continue;
            //repopulate hand 
            Hand.getCards().addAll(CardDeck.drawHand(8 - Hand.getCards().size()));
            Clear.screen();
        }
    }
}