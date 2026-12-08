/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package terlatro;
import java.util.Comparator;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import terlatro.Blind.BlindType;
/**
 *
 * @author Marcus Podnar
 */
public class Main {
        static  Game G1 = new Game("talatro");
        static  GroupOfCards<JokerCard> Jokers = new GroupOfCards<JokerCard>(5);
        static GroupOfCards<PlayingCard> CardDeck = GroupOfCards.standardDeck();
        static Scanner scan = new Scanner(System.in);
        
    public static void main(String[] args) {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "chcp 65001").inheritIO().start().waitFor();
            }
            System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        } catch (Exception e) {
        // Ignore if not running in an interactive Windows console
        }
        Clear.screen();
        /*
        
        
        //Refer to the FullscreenLauncher.java file for details. 
        i didnt make it, found it online and got permission from the prof to use it. - Marcus Podnar
        */
        if (FullscreenLauncher.relaunchIfNeeded(args, Main.class)) {
            return;
        }
        
        BackgroundMusic.start("/audio/balatro.wav"); 
        SplashScreen.showSplash();
        
        JokerCard joke = new JokerCard(JokerCard.JokerType.GREEDY_JOKER);
        Jokers.getCards().add(joke);

        Blind smallBlind = Blind.createSmallBlind(1);
        Blind bigBlind = Blind.createBigBlind(1);
        Blind BossBlind = Blind.createBossBlind(1);

        gameScreen(smallBlind);
        shop();
        gameScreen(bigBlind);
        shop();
        gameScreen(BossBlind);
        //shop();

        //you win      
        System.out.println("" +                                                                                       
           "  ....    ....   ........    .. .    ...          ....      ...  ........  ....      ...      ....  \n" +
           " . @@@@   -@@@= . %@@@@@@@ . .@@@%   =@@@-.       .@@@@ .  .-@@@= #@@@@@@@. @@@@     :@@@=     @@@@.\n" +
           "@@:::-@@@%:::#@@@=:::::::@@@@:::-@@@#:::%@:     @@::::@@ :@%:::#@=:::::::@@::::@@ :@%:::#@- %@-:::@@\n" +
           "@@::::@@@%:-:#@=:::====::::@@:::-@@@#:::%@:     @@::::@@ :@%:::#@*=-:::==@@::::@@ :@%:::#@- %@-:::@@\n" +
           "@@:::-@@@%:::#@=:::****::::@@:::-@@@#:::%@:     @@::::@@ :@%:::#@#*-:::**@@::::::@@@%:::#@- %@-:::@@\n" +
           "@@:::-@@@%:-:#@=:::@@@@::::@@:::-@@@#:::%@:     @@::::@@@@@%:::#@@@=-::@@@@:::::::-@%:::#@- %@-:::@@\n" +
           "@@==:::::-:-=%@=:::@@@@::::@@:::-@@@#:::%@:     @@::::@@:=@%:::#@@@=:::@@@@:::-==:::--::#@- %@-:::@@\n" +
           "@@**==:::-=+*%@=:::@@@@::::@@:::-@@@#:::%@:     @@:::::-:::-:::#@@@=:::@@@@::::**==:::::#@- %@-:::@@\n" +
           "  @@**-::-*#@@@=:::@@@@::::@@:::-@@@#:::%@:     @@::::::==:::::#@@@=:::@@@@::::@@**==:::#@- %@-:::@@\n" +
           "    @@:::=@* *@=-:-@@@@::::@@:-:-@@@#-::%@:     @@::::==**==:::#@@@=:::@@@@::::@@@@*+:::#@- %@-:::@@\n" +
           "    @@:::=@* *@*=-::::-::==@@==:::::-:==%@:     @@::==**@@**==:#@=-:::::-@@::::@@ :@%:::#@- %@@@@@@@\n" +
           "    @@===*@* *@#*========**@@**=======**%@:     @@==**@@ :@@**=%@*=======@@====@@ :@%===%@- %@====@@\n" +
           "    @@***#@*   #@********@@  @@*******%@-       @@**@@     -@%*%@#*******@@****@@ :@@***%@- %@****@@\n" +
           "    ..@@@#.    . %@@@@@@@ .  ..@@@@@@@=         ..@@ .       =@=.#@@@@@@@. @@@@..  .:@@@=    .@@@@ .\n" +
           "      ....       ........      .......            ..          .  ........  ....      ...      .... ");
        Game.wait(5);
        BackgroundMusic.stop();                                                                                              
    }
    /**
     * @author Griffin
     */
    public static void shop(){
        JokerCard O1 = JokerCard.createRandomJoker();
        JokerCard O2 = JokerCard.createRandomJoker();
        JokerCard O3 = JokerCard.createRandomJoker();

        boolean o1 = true;
        boolean o2 = true;
        boolean o3 = true;
        while (true) {
            System.out.println("Money: " + G1.getMoney());
            System.out.println("");

            //this is repeate code but i am not making a method for it
            System.out.println("Jokers: ");
            if(Jokers.getCards().isEmpty())
                System.out.println("no Jokers");
            else{
                for(Card j: Jokers.getCards()){
                    System.out.print(j.getName()+ "; " + j.getDescription());
                }
            }
            System.err.println("\n");
            
            System.err.println("Shop:");
            if(o1)
                System.out.println(O1.toString());
            else
                System.out.println("Card 1, Sold");
            if(o2)
                System.out.println(O2.toString());
            else
                System.out.println("Card 2, Sold");
            if(o3)
                System.out.println(O3.toString());
            else
                System.out.println("Card 3, Sold");
            System.out.println("Select a Joker that you have the money for(1-3) or 4 to exit");
            int sel;
            try {
                sel = Integer.parseInt(scan.nextLine());
            } catch (Exception e) {
                System.out.println("invalid input, enter a number");
                Game.wait(2);
                Clear.screen();
                continue;
            }
            if(sel == 1){
                if(o1 && G1.getMoney() >= O1.getCost()){
                    System.out.println("you got " + O1.getName());
                    Jokers.getCards().add(O1);
                    G1.setMoney(G1.getMoney() - O1.getCost());
                    o1 = false;
                }
                else if(!o1){
                    System.out.println("that card is already sold");
                }
                else{
                    System.out.println("you dont have enough money for that ");
                }
                Game.wait(2);
            }
            else if(sel == 2){
                if(o2 && G1.getMoney() >= O2.getCost()){
                    System.out.println("you got " + O2.getName());
                    Jokers.getCards().add(O2);
                    G1.setMoney(G1.getMoney() - O2.getCost());
                    o2 = false;
                }
                else if(!o2){
                    System.out.println("that card is already sold");
                }
                else{
                    System.out.println("you dont have enough money for that ");
                }
                Game.wait(2);
            }
            else if(sel == 3){
                if(o3 && G1.getMoney() >= O3.getCost()){
                    System.out.println("you got " + O3.getName());
                    Jokers.getCards().add(O3);
                    G1.setMoney(G1.getMoney() - O3.getCost());
                    o3 = false;
                }
                else if(!o3){
                    System.out.println("that card is already sold");
                }
                else{
                    System.out.println("you dont have enough money for that ");
                }
                Game.wait(2);
            }
            else if(sel == 4 ){
                Clear.screen();
                return;
            }
            Clear.screen();
        }
    }
    /**
     * @author Griffin
     * @param blind selects the blind that the player
     */
    public static void gameScreen(Blind blind){
        int hands = 4;
        int discards = 4;  
        CardDeck = GroupOfCards.standardDeck();
        CardDeck.shuffle();
        GroupOfCards<PlayingCard> Hand = new GroupOfCards<PlayingCard>(8);
        
        Hand.getCards().addAll(CardDeck.drawHand(8));
        Hand.getCards().sort(Comparator.comparing(PlayingCard::getRank));
        
        while(G1.getScore() < blind.getTargetScore() && hands > 0){
            System.out.println("Score: " + G1.getScore());
            System.out.println(blind.getName() + " " + blind.getTargetScore());
            if(blind.getType() == BlindType.BOSS)
                System.out.println(blind.getDescription());
            System.out.println("");
            
            System.out.println("Jokers: ");
            if(Jokers.getCards().isEmpty())
                System.out.println("no Jokers");
            else{
                for(Card j: Jokers.getCards()){
                    System.out.print(j.getName()+ "; " + j.getDescription());
                }
            }
            System.out.println("\n");

            System.out.println("Hands: " + hands);
            System.out.println("Discards: " + discards);
            System.out.println("");
            
            System.out.println("Hand:");
            displayCards(Hand);

            System.out.println("\n------------------");
            //i dont love doing one of these but i cant think of a better way --Griffin 
            String selection[];
            while(true){
                System.out.println("select five of your cards by entering their position seprated by a comma");
                selection = scan.nextLine().split("\\s*,\\s*");
                boolean numGreaterThan8 = false;
                boolean nonNumInArray = false;
                boolean dupNum = false;
                try {
                    String last = "-1"; 
                    for(String s: selection){
                        if(Integer.parseInt(s) > Hand.getCards().size() || Integer.parseInt(s) <= 0)
                            numGreaterThan8 = true;
                        else if(Integer.parseInt(s) == Integer.parseInt(last))
                            dupNum = true;
                        last = s;
                    }
                } catch (Exception e) {
                    nonNumInArray = true;
                }
                if(selection.length > 5)
                    System.out.println("invalid input, enter less then 5 cards");
                else if(numGreaterThan8)
                    System.out.println("invalid input, hand only has 8 cards");
                else if(nonNumInArray)
                    System.out.println("invalid input, all inputs must be intagers");
                else if(dupNum)
                    System.out.println("invalid input, duplecate card");
                else
                    break;
            }
            //converts the user input arry to an GroupOfCards representing their input
            GroupOfCards<PlayingCard> select = new GroupOfCards<PlayingCard>(selection.length);
            System.out.println("\nyou selected:");
            for(int i = 0; i < selection.length; i++){
                select.getCards().add(Hand.getCards().get( Integer.parseInt(selection[i]) - 1));
            }
            displayCards(select);
            Hand.getCards().removeAll(select.getCards());
            System.out.println("\nthis combo is " + select.calcCombo(select.getCards(), G1));
            System.out.println("Chips: " + G1.getChips());
            System.out.println("Multi: " + G1.getMult()); 
            System.out.println("what do you want to do(1=play, 2=discard, 3=cancel)");

            int sel = -1;
            boolean con = true;
            while (con) {
                try {
                    sel = scan.nextInt();
                    if(sel < 1 || sel > 3)
                        System.out.println("invalid input, enter a number between 1 and 3");
                    else if(sel == 2 && discards == 0)
                        System.out.println("out of discards, do somthing else");
                    else
                        con = false;
                } catch (Exception e) {
                    System.out.println("invalid input, enter a number");
                    scan.nextLine();
                } 
            }


            scan.nextLine();
            if(sel == 1){
                double score = select.calcHand(select.getCards(), G1, Jokers);
                //with the joker code clearing the screen this ends up hanging in spase 
                System.out.println("selection scores: " + score);
                hands--;

                Game.wait(3);
                
                //this code does the score transfer anmation 
                while (score > 0) {
                    score--;
                    G1.setScore(G1.getScore() + 1);
                    System.out.println("Total: " + G1.getScore());
                    System.out.println("Score: " + score);
                    if(score % 10 == 0)
                        Game.wait(0.5);
                    else if(score % 100 == 0)
                        Game.wait(0.25);
                    else if(score % 1000 == 0)
                        Game.wait(0.025);
                    else
                        Game.wait(0.0025);
                    Clear.screen();
                }
            }
            else if(sel == 2){
                System.out.println("selection is discarded");
                discards--;
            }
            else if(sel == 3){
                Hand.getCards().addAll(select.getCards());
                Hand.getCards().sort(Comparator.comparing(PlayingCard::getRank));
                Clear.screen();
                continue;
            }
            select.getCards().clear();
            Clear.screen();
            //repopulate hand 
            Hand.getCards().addAll(CardDeck.drawHand(8 - Hand.getCards().size()));
            Hand.getCards().sort(Comparator.comparing(PlayingCard::getRank));
        }
        if(G1.getScore() > blind.getTargetScore()){
            System.out.println("you win");
            G1.setMoney(G1.getMoney() + blind.getReward() + hands);
            G1.setScore(0);
        }
        else{
            System.out.println("you lose");
            Game.wait(2);
            BackgroundMusic.stop(); 
            System.exit(0);
        }
    }

    public static void displayCards(GroupOfCards<PlayingCard> cards){
        if(cards.getCards().isEmpty()){
            return;
        }
        String borderTop = "╔═════╗ ".repeat(cards.getCards().size()).trim();
        String borderBot = "╚═════╝ ".repeat(cards.getCards().size()).trim();
        PlayingCard first = cards.getCards().get(0);
        System.out.println(" " +borderTop);
        System.out.println(first.top(cards));
        System.out.println(first.mid(cards));
        System.out.println(first.bot(cards));
        System.out.println(" "+borderBot);
        
        for (int i = 1; i <= cards.getCards().size(); i++) {
            System.out.print("    " + i + "   ");
        }
        System.out.println();
        //int i = 1;
        // for(PlayingCard c: cards.getCards()){
        //     System.out.print(i + "." + c.getName() + ", ");
        //     i++;
        // }
    }
}