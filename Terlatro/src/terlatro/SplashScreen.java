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
            "by Marcus, Jacob and Griffin"
        };

        String[] joker = {
            "                           1Z121i                 ",
            "                       7644Y1121272               ",
            "                     w43Z1211YZ23472              ",
            "                    141Z1ZZ11YYv    1             ",
            "                   g4Z121Z1112Zw    2             ",
            "                  y1ZY21ZZ111111k  2              ",
            "                 nZX1311ZZ11ZY14k                 ",
            "        4876787 752221Z11ZZ1211143 6777777        ",
            "     3kkkkkkkkkkkaYYZZZ11Z111ZZ10kkkkkkkkkkk4     ",
            "    qdkkkkkkkkkk5Z1111Z111Z111Z114jkkkkkkjkkbo    ",
            "   r9kkkkkkkkkj4Z11Z21Z121ZYY121Z14jkkjkkjkkk0n   ",
            "  eekkk08vnakkj3Z111111111111111Z13kkkdlxaakkkfa  ",
            "  edklk3    4j411111Z12345531Z1ZZ1Z2j4y   2kkkga  ",
            " 2  rj 1   z34Z111g            i112141x   1 jr  1 ",
            " 2     1   vZ1126nwx          zwo51112s   2     1 ",
            "  dq  2   p3113ijkkkkk      kkkkkki1114m   2  ta  ",
            "    qq    q4Z1kpkmsrqpky  zknqqsmkpp115n    pqz   ",
            "          q433   qkkkk      kkkko   414n          ",
            "            4v             y         2z           ",
            "          qc   3       xvuv       3   gn          ",
            "          qb   521Z2454444454411113   gn          ",
            "            cv  k7ZZ2eeeeeeef3Z27i   e            ",
            "              3  o31Z4      41Z1n  2              ",
            "              ti   pZZ1ZZ1ZZ11p   nt              ",
            "           z333x      644446      y3332n          ",
            "      89dfghiiijox              xnjjjhjhgq98      ",
            "   n77iijiiimnnppvvpxuvyz  yvvonnoyznqpjiiij83l   ",
            " 3chjjiijmnnno ppjiiihlmmnr liiijnoompntynmkiihb3 ",
            "v8fiiilnnnnotvojiiiijmmmmnovtmjjiijknnmmovtnmjjg8v",
            "3hihgffkmmtvnmhiijjkllceddfmzomjiijimonmmmndggjjg3",
            "2fgffffeiqrnkjiiijjiffffffegfilnjiijjkmnlhegfffhp2",
            "3bfffgeed3gjiiiijjfgffffedfffgfjkjhiiijh4deegfc81 ",
            "1948b51   p7ijjifffeff7    6cgfgikjjii7o   544222 ",
            "241152    q8iiiifffge2      1ehgfgjjii8n    212Z3 ",
            " 1Z1a     q8iiiigffd3        2cffgiiii9n     d2a  ",
            "           idiiffbam          oabffiidiy          ",
            "          q233de4t              w227814n          ",
            "          q11222                  Z31Y3n          ",
            "            122                    232x           "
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