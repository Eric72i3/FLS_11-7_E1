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
        int maxschaden = 12;
        int richtig = 0;
        int dammedgetest = 0;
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


        int[] da = new int[AnzahlBuchstaben];
        char[] chars = wörter.get(zufallsIndex).toCharArray();

        System.out.println("Einzelne Buchstaben:");
        for (char c : chars) {
            System.out.println(c);//Debugg
        }

        while(dammedge < maxschaden) {
            System.out.print("Gib einen Buchstaben ein: ");
            buchstabe = scanner.next().charAt(0);
            System.out.println("Du hast den Buchstaben '" + buchstabe + "' eingegeben.");
            System.out.println();

            for(int i = 0; i < chars.length; i++) {
                if (chars[i] == buchstabe) {
                    vorhanden++;
                    System.out.println("i: " + i);
                    da[i] = 1;
                    System.out.println("da: " + da[i]);
                    System.out.println("test1");
                }else{
                    dammedgetest++;
                    System.out.println("test2");
                }
            }

            for(int i = 0; i < chars.length; i++) {
                    if (da[i] == 1) {
                        System.out.print(chars[i] + " ");
                    } else {
                        System.out.print("_ ");
                    }
            }
            System.out.println();

            if (dammedgetest != AnzahlBuchstaben)
            {
                richtig =richtig + vorhanden;
            } else {
                dammedge ++;
            }
            vorhanden = 0;
            dammedgetest = 0;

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
