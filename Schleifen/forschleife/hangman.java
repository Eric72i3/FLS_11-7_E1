// Probleme: Wenn Richtig  vorkommt und man es zmei mal errät, wird es nicht als fehler gezählt.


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
        char buchstabe = ' '; //eingegebener Buchstabe
        int vorhanden = 0;  //Test ob und wie odt der buchstabe im wort vorhanen ist danach wird es zu richtig addiert und auf 0 gesetzt
        int dammedge = 0;  // Der schaden
        int maxschaden = 12; // Max fehler
        int richtig = 0;  // Anzahl der tatsächlich erratenen Buchstaben
        //Ki Anfang
        Path wortDatei = Path.of("Schleifen", "forschleife", "wörter");
        List<String> wörter = Files.readAllLines(wortDatei);

        int zufallsIndex = (int) (Math.random() * wörter.size());//  wörter.get(zufallsIndex) ist das Zufallswort
       // System.out.println("Zufallswort: " + wörter.get(zufallsIndex));// Ausgabe des Zufallswortes zum Testen
       String wort = wörter.get(zufallsIndex).toUpperCase(); // Konvertiert das Wort in Kleinbuchstabeno
        int AnzahlBuchstaben = wort.length();// testet die anzahl der Buchstaben
        // System.out.println("Anzahl der Buchstaben: " + AnzahlBuchstaben);// Ausgabe der Anzahl der Buchstaben zum Testen
        //Ki Ende

        System.out.println();
        for(int i = 0; i < AnzahlBuchstaben; i++) {
            System.out.print("_ ");
        }
        System.out.println();



        boolean[] da = new boolean[AnzahlBuchstaben];
        char[] chars = wort.toCharArray();

       // System.out.println("Einzelne Buchstaben:");  // EInzelne Buchstaben Ausgabe
       // for (char c : chars) {
       //     System.out.println(c);//Debugg
       // }

        while(dammedge < maxschaden) {
            System.out.print("Gib einen Buchstaben ein: ");
            buchstabe = scanner.next().charAt(0);
            buchstabe = Character.toUpperCase(buchstabe); // Konvertiert den Buchstaben in Großbuchstaben
            System.out.println("Du hast den Buchstaben '" + buchstabe + "' eingegeben.");
            System.out.println();

            for(int i = 0; i < chars.length; i++) {
                if (chars[i] == buchstabe) { // prüfung ob der Buchstabe im Wort vorhanden ist
                   if (da[i] == true) {
                        System.out.println("Du hast den Buchstaben '" + buchstabe + "' bereits erraten.");
                    } else {
                    vorhanden++;
                  //  System.out.println("i: " + i); // Anzeige der Position des Buchstabens im Wort
                    da[i] = true;
                  //  System.out.println("da: " + da[i]); // Anzeige der Position des Buchstabens im Array da 
                   // System.out.println("test1");
                }
            }
            }

            for(int i = 0; i < chars.length; i++) {
                    if (da[i] == true) {
                        System.out.print(chars[i] + " ");
                    } else {
                        System.out.print("_ ");
                    }
            }
            System.out.println();

            if (vorhanden >= 1)
            {
                richtig =richtig + vorhanden;
            } else {
                dammedge ++;
            }
            vorhanden = 0;
            

            if(richtig == AnzahlBuchstaben){
                System.out.println("Du hast das Wort erraten!");
                System.exit(0);
            }

            System.out.println("Vorhanden: " + richtig + " | Dammedge: " + dammedge);

        }

        System.out.println("Du hast verloren!");
        System.exit(0);

    }

}

