package Arrays;
import java.util.scanner;
public class Komode {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Gib eine Zahl von 1 bis 7 ein, um den Wochentag anzugeben: ");
    int wochentag = scanner.nextInt();
    String[] sockenfabe = {"rot", "blau", "grün", "grau", "orange", "schwarz", "weiß"};
    wochentag = wochentag - 1;
    System.out.println("Die Farbe der Socke für den " + (wochentag + 1) + ". Wochentag ist: " + sockenfabe[wochentag]);
}
