package terlatro;
/*
@author Marcus Podnar
*/
import java.io.IOException;
public class Clear {

    private Clear() {
    }

    public static void screen() {
        if (System.console() == null) {
            System.out.print("\n".repeat(50));
            System.out.flush();
            return;
        }

        try {
            String os = System.getProperty("os.name", "").toLowerCase();
            int exitCode = (os.contains("win")
                    ? new ProcessBuilder("cmd", "/c", "cls")
                    : new ProcessBuilder("clear"))
                    .inheritIO()
                    .start()
                    .waitFor();

            if (exitCode != 0) {
                ansiClear();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ansiClear();
        } catch (IOException e) {
            ansiClear();
        }
    }

    private static void ansiClear() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}

/*

Implement with Clear.screen();

*/