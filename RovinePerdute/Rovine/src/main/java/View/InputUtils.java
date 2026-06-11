package View;

import java.util.Scanner;

public class InputUtils {

    private static final Scanner scanner = new Scanner(System.in);

    // Costruttore anonimo (requisito fondamentale per una classe utils)
    private InputUtils() {
    }

    public static String chiediInput(String fraseInput, String cursore) {
        System.out.println(fraseInput);
        System.out.print(cursore);

        return scanner.nextLine();
    }

    public static void stampaStringa(String str) {
        System.out.println(str);
    }

    public static void stampaSpaziConConferma(int nSpazi, String messaggioConferma) {
        System.out.print(messaggioConferma);
        scanner.nextLine();
        for (int i = 0; i < nSpazi; i++) {
            System.out.println();
        }
    }

    public static void stampaSpaziNascosti(int nSpazi) {
        for (int i = 0; i < nSpazi; i++) {
            System.out.println();
        }
    }

}
