import java.util.Locale;
import java.util.Scanner;

public class TextAdventure {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Der vergessene Mondtempel ===");
        System.out.println("Der Nebel lichtet sich. Vor dir liegen zwei Wege.");
        int route = readChoice(scanner, "Nimmst du den Waldweg (1) oder den Flussweg (2)?", 1, 2);
        if (route == -1) {
            return;
        }

        if (route == 1) {
            System.out.println("Zwischen den Bäumen findest du eine Inschrift: Sie weist zum Mondtempel.");
        } else {
            System.out.println("Du folgst dem Fluss bis zu einem Tempel, halb verborgen im Fels.");
        }

        System.out.println("\nEine Steintür versperrt den Eingang.");
        System.out.println("Darauf steht ein Rätsel:");
        System.out.println("\"Ich komme immer, bin aber nie hier. Was bin ich?\"");
        System.out.print("Deine Antwort: ");
        if (!scanner.hasNextLine()) {
            return;
        }

        String answer = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
        if (answer.equals("morgen")) {
            System.out.println("Die Tür gleitet auf. Im Tempel schimmert ein Mondstein.");
            int choice = readChoice(scanner, "Nimmst du den Mondstein (1) oder lässt du ihn ruhen (2)?", 1, 2);
            if (choice == -1) {
                return;
            }

            if (choice == 1) {
                System.out.println("Du hebst den Stein auf. Sein Licht führt dich sicher aus dem Tempel.");
                System.out.println("ENDE: Der Hüter des Mondsteins");
            } else {
                System.out.println("Du lässt den Schatz zurück. Der Tempel öffnet dir dankbar den Heimweg.");
                System.out.println("ENDE: Das ruhige Gewissen");
            }
        } else {
            System.out.println("Die Tür erzittert. Ein steinerner Hüter erwacht!");
            int choice = readChoice(scanner, "Rennst du hinaus (1) oder bittest du um Gnade (2)?", 1, 2);
            if (choice == -1) {
                return;
            }

            if (choice == 1) {
                System.out.println("Du entkommst knapp und kehrst mit einer unglaublichen Geschichte heim.");
                System.out.println("ENDE: Die Flucht aus dem Tempel");
            } else {
                System.out.println("Der Hüter erkennt deinen Mut und verrät dir die Antwort: morgen.");
                System.out.println("Er lässt dich gehen und versiegelt den Tempel wieder.");
                System.out.println("ENDE: Der Hüter vergibt");
            }
        }
    }

    private static int readChoice(Scanner scanner, String prompt, int... validChoices) {
        while (true) {
            System.out.println(prompt);
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                return -1;
            }

            String input = scanner.nextLine().trim();
            for (int choice : validChoices) {
                if (input.equals(Integer.toString(choice))) {
                    return choice;
                }
            }

            System.out.println("Bitte gib eine der angebotenen Zahlen ein.");
        }
    }
}
