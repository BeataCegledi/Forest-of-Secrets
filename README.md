# Forest of Secrets

> Ein Schatzsuche-Spiel mit Java Swing: Mit Auto oder Hund durch den Wald fahren, versteckte Schätze und das Schloss finden — entwickelt im Rahmen der Ausbildung zur Fachinformatikerin Anwendungsentwicklung.

## Projektbeschreibung

Auf einem 15×15-Spielfeld verstecken sich hinter Bäumen Schätze und ein Schloss. Die Spielfigur bewegt sich Zelle für Zelle, jeder Schritt kostet Energie, Energiequellen füllen sie wieder auf. Das Projekt trennt Spiellogik, Model und Oberfläche konsequent: Model und Logik kennen keine Grafik, nur eine einzige Klasse ordnet den Spielobjekten ihr Aussehen zu.

## Funktionsumfang

### Eingaben
- Startseite: Spielmodus (NORMAL / PRO) und Spielfigur (Auto / Hund)
- Steuerung mit Pfeiltasten oder den Pfeil-Buttons

### Regeln / Logik
| Bedingung | Ergebnis |
|---|---|
| Schritt | kostet 30 Energie (Start: 1500); am Rand geht es auf der anderen Seite weiter |
| Feld mit Energiequelle (Tankstelle bzw. Knochen) | Energie wieder voll |
| Baum mit Schatz | Schatz wird aufgedeckt und in der Schatzleiste angezeigt |
| PRO: Schatz in falscher Reihenfolge | Schatz wird kurz gezeigt, bleibt aber im Baum |
| PRO: Schloss vor allen gesuchten Schätzen | Schloss bleibt verschlossen |
| Schloss gefunden | Gewonnen |
| Energie reicht nicht für einen Schritt | Game Over |

### Ausgabe
- Spielfeld mit Gitter, Figuren und Schatzleiste (skaliert mit der Fenstergröße)
- Infozeilen: Energie, gesuchte Schätze (PRO), Meldung zum letzten Zug
- Dialog bei Spielende mit „Nochmal spielen?“

## Verwendete Java-Konzepte

| Konzept | Anwendung im Projekt |
|---|---|
| Schichtentrennung (model / logic / draw / gui) | Logik ohne UI-Abhängigkeit, Zuordnung Model → Grafik nur in `Darstellung` |
| `sealed` Klassen | `Element` erlaubt genau `Schatz`, `Schloss`, `Power` |
| Pattern-Matching-`switch` mit `when` und `yield` | Auswertung eines Zugs in `Game`, Symbolzuordnung in `Darstellung` |
| `record` | `Position` (Rasterkoordinaten), `Placed` im `Board` |
| `enum` mit Feldern und Methodenreferenzen | `Direction` (Verschiebung), `MoveResult` (Meldung), `Symbol` (Zeichenmethode) |
| Funktionales Interface | `Drawable`, umgesetzt per Methodenreferenz `Shapes::baum` |
| Swing: `JPanel`, Layouts, `paintComponent`, `Graphics2D.scale` | Skalierbares Spielfeld, Wechsel zwischen Start- und Spielseite |
| Key Bindings (`InputMap` / `ActionMap`) | Pfeiltasten unabhängig vom Fokus |
| `Deque` / `ArrayDeque` | Reihenfolge der gesuchten Schätze im PRO-Modus |
| Unbenannte Variablen `_`, Flexible Constructor Bodies | Moderne Sprachmittel aus Java 22–25 |

## Ausführen

```powershell
./build.ps1
java -cp bin fos.gui.Main
```

Alternativ in Eclipse importieren (*File → Import → Existing Projects into Workspace*) und `fos.gui.Main` starten.

> **Voraussetzungen:** Java 25 (mindestens Java 22) — keine externen Bibliotheken nötig

## Über die Entwicklerin

Dieses Projekt entstand als Übungsaufgabe in der Ausbildung zur Fachinformatikerin Anwendungsentwicklung.
Ausgangspunkt war ein in der Aufgabe vorgegebener Code. Ich habe ihn analysiert und anschließend vollständig neu geschrieben; aus dem Original stammen nur noch die Zeichnungen der Figuren und das Interface `Drawable`.
Das Projekt zeigt meine Fähigkeit, ein Programm sauber in Schichten aufzuteilen, moderne Java-Sprachmittel gezielt einzusetzen und eine Swing-Oberfläche ohne Spiellogik in der UI zu bauen.
