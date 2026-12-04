package Schleifen.forschleife;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class HangmanGUI {
    private static final int MAX_FEHLER = 12;
    private static final Color HINTERGRUND = new Color(16, 24, 40);
    private static final Color KARTE = new Color(30, 41, 59);
    private static final Color AKZENT = new Color(56, 189, 248);
    private static final Color TEXT = new Color(241, 245, 249);
    private static final Color GEDAEMPFT = new Color(148, 163, 184);
    private static final String[] BUCHSTABEN = {
            "QWERTZUIOP", "ASDFGHJKL", "YXCVBNMÄÖÜ"
    };

    private final JFrame fenster = new JFrame("Hangman");
    private final JLabel wortAnzeige = new JLabel("", SwingConstants.CENTER);
    private final JLabel statusAnzeige = new JLabel("Wähle einen Buchstaben.", SwingConstants.CENTER);
    private final JLabel fehlerAnzeige = new JLabel("", SwingConstants.CENTER);
    private final Zeichnung zeichnung = new Zeichnung();
    private final List<String> woerter;
    private final Random zufall = new Random();
    private final JButton[] buchstabenTasten = new JButton[29];
    private String wort;
    private boolean[] gefunden;
    private int fehler;
    private boolean spielBeendet;

    private HangmanGUI(List<String> woerter) {
        this.woerter = woerter;
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenster.setMinimumSize(new Dimension(760, 650));
        fenster.setSize(900, 720);
        fenster.setLocationRelativeTo(null);
        fenster.setContentPane(erstelleOberflaeche());
        neuesSpiel();
    }

    private JPanel erstelleOberflaeche() {
        JPanel hauptbereich = new JPanel(new BorderLayout(24, 24));
        hauptbereich.setBackground(HINTERGRUND);
        hauptbereich.setBorder(BorderFactory.createEmptyBorder(28, 36, 30, 36));

        JPanel kopf = new JPanel();
        kopf.setOpaque(false);
        kopf.setLayout(new BoxLayout(kopf, BoxLayout.Y_AXIS));
        JLabel titel = new JLabel("HANGMAN");
        titel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        titel.setForeground(TEXT);
        titel.setFont(new Font("SansSerif", Font.BOLD, 30));
        JLabel untertitel = new JLabel("Errate das Wort, bevor der Galgen vollständig ist");
        untertitel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        untertitel.setForeground(GEDAEMPFT);
        untertitel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        kopf.add(titel);
        kopf.add(Box.createVerticalStrut(6));
        kopf.add(untertitel);
        hauptbereich.add(kopf, BorderLayout.NORTH);

        JPanel spielbereich = new JPanel(new GridLayout(1, 2, 20, 0));
        spielbereich.setOpaque(false);
        zeichnung.setBackground(KARTE);
        zeichnung.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        spielbereich.add(zeichnung);

        JPanel wortKarte = new JPanel();
        wortKarte.setBackground(KARTE);
        wortKarte.setBorder(BorderFactory.createEmptyBorder(24, 22, 24, 22));
        wortKarte.setLayout(new BoxLayout(wortKarte, BoxLayout.Y_AXIS));

        JLabel wortTitel = new JLabel("DEIN WORT");
        wortTitel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        wortTitel.setForeground(GEDAEMPFT);
        wortTitel.setFont(new Font("SansSerif", Font.BOLD, 13));
        wortAnzeige.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        wortAnzeige.setForeground(TEXT);
        wortAnzeige.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        wortAnzeige.setBorder(BorderFactory.createEmptyBorder(24, 0, 20, 0));
        statusAnzeige.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        statusAnzeige.setForeground(TEXT);
        statusAnzeige.setFont(new Font("SansSerif", Font.BOLD, 16));
        fehlerAnzeige.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        fehlerAnzeige.setForeground(GEDAEMPFT);
        fehlerAnzeige.setFont(new Font("SansSerif", Font.PLAIN, 14));
        fehlerAnzeige.setBorder(BorderFactory.createEmptyBorder(12, 0, 0, 0));

        wortKarte.add(Box.createVerticalGlue());
        wortKarte.add(wortTitel);
        wortKarte.add(wortAnzeige);
        wortKarte.add(statusAnzeige);
        wortKarte.add(fehlerAnzeige);
        wortKarte.add(Box.createVerticalGlue());
        spielbereich.add(wortKarte);
        hauptbereich.add(spielbereich, BorderLayout.CENTER);

        JPanel fussbereich = new JPanel();
        fussbereich.setOpaque(false);
        fussbereich.setLayout(new BoxLayout(fussbereich, BoxLayout.Y_AXIS));
        JPanel tastatur = erstelleTastatur();
        tastatur.setAlignmentX(JPanel.CENTER_ALIGNMENT);
        fussbereich.add(tastatur);
        fussbereich.add(Box.createVerticalStrut(14));

        JButton neustart = new JButton("Neues Spiel");
        neustart.setAlignmentX(JButton.CENTER_ALIGNMENT);
        neustart.setFocusPainted(false);
        neustart.setForeground(HINTERGRUND);
        neustart.setBackground(AKZENT);
        neustart.setFont(new Font("SansSerif", Font.BOLD, 14));
        neustart.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        neustart.addActionListener(event -> neuesSpiel());
        fussbereich.add(neustart);
        hauptbereich.add(fussbereich, BorderLayout.SOUTH);
        return hauptbereich;
    }

    private JPanel erstelleTastatur() {
        JPanel tastatur = new JPanel();
        tastatur.setOpaque(false);
        tastatur.setLayout(new BoxLayout(tastatur, BoxLayout.Y_AXIS));
        int index = 0;
        for (String zeile : BUCHSTABEN) {
            JPanel tastenZeile = new JPanel(new GridLayout(1, zeile.length(), 6, 0));
            tastenZeile.setOpaque(false);
            for (char buchstabe : zeile.toCharArray()) {
                JButton taste = new JButton(String.valueOf(buchstabe));
                taste.setPreferredSize(new Dimension(43, 40));
                taste.setFocusPainted(false);
                taste.setForeground(TEXT);
                taste.setBackground(KARTE);
                taste.setFont(new Font("SansSerif", Font.BOLD, 14));
                taste.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105)));
                taste.addActionListener(event -> rateBuchstaben(buchstabe));
                buchstabenTasten[index++] = taste;
                tastenZeile.add(taste);
            }
            if (tastatur.getComponentCount() > 0) {
                tastatur.add(Box.createVerticalStrut(6));
            }
            tastatur.add(tastenZeile);
        }
        return tastatur;
    }

    private void neuesSpiel() {
        wort = woerter.get(zufall.nextInt(woerter.size())).toUpperCase(Locale.GERMAN);
        gefunden = new boolean[wort.length()];
        for (int i = 0; i < wort.length(); i++) {
            gefunden[i] = !Character.isLetter(wort.charAt(i));
        }
        fehler = 0;
        spielBeendet = false;
        for (JButton taste : buchstabenTasten) {
            if (taste != null) {
                taste.setEnabled(true);
                taste.setForeground(TEXT);
                taste.setBackground(KARTE);
            }
        }
        statusAnzeige.setText("Wähle einen Buchstaben.");
        statusAnzeige.setForeground(TEXT);
        aktualisiereAnzeige();
    }

    private void rateBuchstaben(char buchstabe) {
        if (spielBeendet) {
            return;
        }
        boolean gefundenInWort = false;
        for (int i = 0; i < wort.length(); i++) {
            if (wort.charAt(i) == buchstabe && !gefunden[i]) {
                gefunden[i] = true;
                gefundenInWort = true;
            }
        }

        JButton taste = findeTaste(buchstabe);
        if (taste != null) {
            taste.setEnabled(false);
            taste.setBackground(gefundenInWort ? new Color(22, 101, 52) : new Color(127, 29, 29));
        }

        if (gefundenInWort) {
            statusAnzeige.setText("Richtig! Der Buchstabe ist enthalten.");
            boolean allesGefunden = true;
            for (int i = 0; i < wort.length(); i++) {
                if (!gefunden[i]) {
                    allesGefunden = false;
                    break;
                }
            }
            if (allesGefunden) {
                spielBeendet = true;
                statusAnzeige.setText("Gewonnen! Sehr gut!");
                statusAnzeige.setForeground(new Color(74, 222, 128));
            }
        } else {
            fehler++;
            statusAnzeige.setText("Leider nicht dabei. Versuch es weiter!");
            if (fehler >= MAX_FEHLER) {
                spielBeendet = true;
                statusAnzeige.setText("Verloren! Das Wort war: " + wort);
                statusAnzeige.setForeground(new Color(248, 113, 113));
            }
        }
        if (spielBeendet) {
            for (JButton buchstabenTaste : buchstabenTasten) {
                if (buchstabenTaste != null) {
                    buchstabenTaste.setEnabled(false);
                }
            }
        }
        aktualisiereAnzeige();
    }

    private JButton findeTaste(char buchstabe) {
        for (JButton taste : buchstabenTasten) {
            if (taste != null && taste.getText().charAt(0) == buchstabe) {
                return taste;
            }
        }
        return null;
    }

    private void aktualisiereAnzeige() {
        StringBuilder anzeige = new StringBuilder("<html><div style='letter-spacing:5px'>");
        for (int i = 0; i < wort.length(); i++) {
            if (i > 0) {
                anzeige.append("&nbsp;");
            }
            anzeige.append(gefunden[i] ? wort.charAt(i) : "_");
        }
        anzeige.append("</div></html>");
        wortAnzeige.setText(anzeige.toString());
        fehlerAnzeige.setText("Fehler: " + fehler + " / " + MAX_FEHLER);
        zeichnung.setFehler(fehler);
    }

    private static List<String> ladeWoerter() throws Exception {
        Path wortDatei = Path.of("Schleifen", "forschleife", "wörter");
        List<String> woerter = new ArrayList<>();
        for (String zeile : Files.readAllLines(wortDatei)) {
            String wort = zeile.trim();
            if (!wort.isEmpty()) {
                woerter.add(wort);
            }
        }
        if (woerter.isEmpty()) {
            throw new IllegalStateException("Die Wortliste ist leer.");
        }
        return woerter;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                HangmanGUI spiel = new HangmanGUI(ladeWoerter());
                spiel.fenster.setVisible(true);
            } catch (Exception fehler) {
                JOptionPane.showMessageDialog(
                        null,
                        "Die Wortliste konnte nicht geladen werden: " + fehler.getMessage(),
                        "Hangman",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    private static class Zeichnung extends JPanel {
        private static final long serialVersionUID = 1L;
        private int fehler;

        private Zeichnung() {
            setPreferredSize(new Dimension(300, 360));
        }

        private void setFehler(int fehler) {
            this.fehler = fehler;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics grafik) {
            super.paintComponent(grafik);
            Graphics2D g = (Graphics2D) grafik.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(203, 213, 225));
            g.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            if (fehler >= 1) g.drawLine(58, 300, 240, 300);
            if (fehler >= 2) g.drawLine(105, 300, 105, 50);
            if (fehler >= 3) g.drawLine(105, 50, 220, 50);
            if (fehler >= 4) g.drawLine(220, 50, 220, 82);
            if (fehler >= 5) g.drawOval(200, 82, 40, 40);
            if (fehler >= 6) g.drawLine(220, 122, 220, 205);
            if (fehler >= 7) g.drawLine(220, 145, 185, 175);
            if (fehler >= 8) g.drawLine(220, 145, 255, 175);
            if (fehler >= 9) g.drawLine(220, 205, 190, 250);
            if (fehler >= 10) g.drawLine(220, 205, 250, 250);
            if (fehler >= 11) {
                g.setColor(new Color(248, 113, 113));
                g.fillOval(210, 96, 5, 5);
            }
            if (fehler >= 12) {
                g.fillOval(225, 96, 5, 5);
            }
            g.dispose();
        }
    }
}
