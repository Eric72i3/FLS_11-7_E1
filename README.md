# FLS_11-7_E1

## Beschreibung

Dieses Projekt wurde im Rahmen meiner Schularbeit erstellt. Es handelt sich um
ein einfaches Java-Programm, das den Text `Hello, World!` in der Konsole ausgibt.

## Voraussetzungen

Für die Ausführung wird eine installierte Java-Version benötigt.

## Verwendung

Das Programm kann mit folgenden Befehlen gestartet werden:

```bash
javac -d out hello_world/Hello_World.java
java -cp out hello_world.Hello_World
```

Als Ausgabe erscheint:

```text
Hello, World!
```

## Dateistruktur

```text
FLS_11-7_E1/
├── hello_world/
│   └── Hello_World.java
├── n_und_t_bei_println/
│   └── n_und_t_bei_println.java
└── README.md
```

## Lernziel

Mit diesem Beispiel übe ich die Grundlagen von Java: Klassen, die
`main`-Methode und die Ausgabe mit `System.out.println`.

## Textadventure

Im Ordner `TextAdventure` liegt ein deutschsprachiges Konsolenabenteuer mit
Entscheidungen, einem Rätsel und vier möglichen Enden. Zum Kompilieren und
Starten im Projektverzeichnis:

```bash
javac -d out/text-adventure TextAdventure/TextAdventure.java
java -cp out/text-adventure TextAdventure
```
