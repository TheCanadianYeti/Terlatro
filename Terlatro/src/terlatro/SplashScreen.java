/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package terlatro;

/**
 *
 * @author Marcus Podnar
 */
public class SplashScreen {

    public static void showSplash() {
        String[] banner = {                                                                                                                                                                                                        
"                                                                                   fnjnjjjnnnrnjnnn                 ",
"                                                                                  jjn:   ;,,::,,::,nnnnn            ",
"                                      nnnnnnnnn               nnnnnnnnn       nnnn:;^ \";:'''''''',,,,,Innn          ",
"                                 nnnnnnnnnnnnnnnnnnn     nnnnnnn       nnnnnnnnn,,:''''''''''''''''''::,nnnn        ",
"                             nnnnnnnnnnnnnnnnnnnnnnnnnnnnxx                 ixnnII'''''''''''''''''''''::,nnnn      ",
"                          xxnnnnnnnnnnnnnnxxxxxxxxnnnn[[[                     [[nn'''''''''''''''''''''':,,,nnx     ",
"                        nnnnnnnnnnnnxxxxxxxxxxxxxxnnnn                            t\"''''''''''''''''''''``,,--n     ",
"                      nnnnnnnnnnnxxxxxxxxxxxxxxxxxnn                              n\"'''''''''''''''''''''',,,:n     ",
"                      nnnnnnnnnxxxxxxxxxxxxxxxxxnn                                 xn''''''''''''''''''''''',,:nn   ",
"                     nnnnnnnxxxxxxxxxxxxxxxxxxnnnn                                 xn''''''''''''''''''''''''',nn   ",
"                     nnnnnxxxxxxxxxxxxxxxxxxxxnnx                           !nnnnn xn''''''''''''''''''''''''',nn   ",
"                     nnnxxxxxxxxxxxxxxxxxxxxxxnnx                          n    ''nnn''''''''''''''''''''''',::jj   ",
"                   jnnnnnnnnnnnnnnnxxxxxxxxxxnn                 jn            xn``'nn``'`'''nnnx''''''^nnnnnnjnnj   ",
"                   jnjxxnxnnnnn/xnxxxxxxxxxxxnn                nnx          >xnn   ' '`  'nnnn'''''''nnn      jjj   ",
"                   nnnnnnn   nnnjnxxnnnnnnxxxnn                nnn       nnnnnnn''''''` 'nnnnn'''''nn          jn   ",
"                   nnn           nnxxxnnnnnnnnnnx            n  nn     nnnn !n.''''''nnnnnnn'''''nn                 ",
"                   nn            nnnxxxxnx     nnnnn         n  nn   ^nnn   !n.''''nn    n\"'''''nnn                 ",
"                                   nxxxxxnn         nnn<   nn   nn  nnn    n>'''nnn    nnn\"'''''n                   ",
"                                   nnnxxxnnnn         nnn  nn   nnnnn      n>'nnnn     nn'nnnnnnnnnnnnnn            ",
"                                    nnxxxxxnn           nnnnn   nnnn       nnnnn     nnnnnnn       nnnn             ",
"                                    nnnnnnnnxnn          nn     nn         nnn       nnnn        nnnn               ",
"                                 nnnnn    nnnnn                                                 nnn                 ",
"                               nnnnn                                                          nnn                   ",
"                                    nnnn     nnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnn            nnnn                    ",
"                                      nnnnnnnnn                               nnnnnjjjjjjn  nn                      ",
"                                    jn                                                    xxjn                      ",
"                                      jnjjj                                                 jn                      ",
"                                           xnnnnnnnnnnnnnnnnn          nnnnnnnnnnnjjnxnjjnnn                        ",
"                                                            nnnnnnnnnnnnnn                                           ",
            " ___                             __  __        ______         _       _                                             ",
            " \\  \\                 ( )       (  \\/  )       |_   _|__ _ __| | __ _| |_ _ __  _____      /\\        /\\        ",
            "  \\  \\              ( )|( )      \\    /         | |/ _ \\ '__|| |/ _` | __| '__|/  _  \\    /  \\     /    \\       ", 
            "  /  /                / \\         \\  /          | |  __/| |  | | (_| | |_| |   | (_) |    \\  /    (__/\\__)            ",
            " /__/                 ---          v            |_|\\___ |_|  |_|\\__,_|\\__|_|   \\_____/     \\/       /__\\             ",
            " ",
            "                                                     by Marcus, Jacob and Griffin"
        };

        Clear.screen();
        System.out.print("\033[?25l");

        /*for (String line : joker) {
            System.out.println(line);
        }
        */
        for (String line : banner) {
            System.out.println(line);
        }
        
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            //System.out.print("\033[?25h");
            //System.out.flush();
            Clear.screen();
        }
    }
}