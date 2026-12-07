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
            " _____          _       _             ",
            "|_   _|__ _ __ | | __ _| |_ _ __ ___  ",
            "  | |/ _ \\ '__|| |/ _` | __| '__/ _ \\ ",
            "  | |  __/ |   | | (_| | |_| | | (_) |",
            "  |_|\\___|_|   |_|\\__,_|\\__|_|  \\___/ ",
            "",
            "by Marcus, Jacob and Griffin"
        };

        Clear.screen();
        System.out.print("\033[?25l");

        for (String line : banner) {
            System.out.println(line);
        }

        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.print("\033[?25h");
            System.out.flush();
            Clear.screen();
        }
    }
}