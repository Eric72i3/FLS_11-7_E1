package Schleifen.forschleife;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class hangman {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Willkommen zu Hangman!");
        char buchstabe = ' ';
        int vorhanden = 0;
        int dammedge = 0;
        int anzahlVersuche = 0;
        Path wortDatei = Path.of("Schleifen", "forschleife", "wörter");
        List<String> wörter = Files.readAllLines(wortDatei);

        int zufallsIndex = (int) (Math.random() * wörter.size());//  wörter.get(zufallsIndex) ist das ist das Zufallswort
        System.out.println("Zufallswort: " + wörter.get(zufallsIndex));// Debug
        int AnzahlBuchstaben = wörter.get(zufallsIndex).length();// testet die anzahl der Buchstaben
        System.out.println("Anzahl der Buchstaben: " + AnzahlBuchstaben);// Debug

        System.out.println();
        for(int i = 0; i < AnzahlBuchstaben; i++) {
            System.out.print("_ ");
        }
        System.out.println();
        anzahlVersuche = AnzahlBuchstaben + 3;


        char[] chars = wörter.get(zufallsIndex).toCharArray();

        System.out.println("Einzelne Buchstaben:");
        for (char c : chars) {
            System.out.println(c);//Debugg
        }

        for(int i = 0; i < anzahlVersuche; i++) {
            System.out.println("Du hast noch " + (anzahlVersuche - i) + " Versuche übrig.");
            System.out.print("Gib einen Buchstaben ein: ");
            buchstabe = scanner.next().charAt(0);
            System.out.println("Du hast den Buchstaben '" + buchstabe + "' eingegeben.");
            System.out.println();
            for(char c : chars) {
                if (c == buchstabe) {
                    vorhanden++;
                }else{
                    dammedge++;

                }
            }
            if(vorhanden == anzahlVersuche){
                System.out.println("Du hast das Wort erraten!");
                break;
            }

            System.out.println("Vorhanden: " + vorhanden + " | Dammedge: " + dammedge);

        }

        }

}
