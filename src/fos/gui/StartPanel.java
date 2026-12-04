package fos.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import fos.draw.Board;
import fos.logic.GameMode;
import fos.model.Spieler;

/** Die Startseite: Spielbeschreibung und Auswahl von Spielmodus und Spielfigur. */
public final class StartPanel extends JPanel {

	/** Versionskennung für die Serialisierung. */
	private static final long serialVersionUID = 1L;

	/** Spielbeschreibung auf der Startseite. */
	private static final String BESCHREIBUNG = """
			Du fährst als Auto (oder läufst als Hund) durch den Wald. \
			Hinter den Bäumen verstecken sich Schätze und das Schloss. \
			Jeder Schritt kostet Energie, Tankstellen (bzw. Knochen) füllen sie wieder auf.

			Findest du das Schloss, hast du gewonnen. Ist die Energie leer, ist das Spiel vorbei.

			NORMAL: Die Schätze dürfen in beliebiger Reihenfolge gesammelt werden.
			PRO: Die gesuchten Schätze müssen in der angezeigten Reihenfolge gefunden werden, \
			erst danach öffnet sich das Schloss.

			Steuerung: Pfeiltasten oder die Buttons im Spiel.""";

	/** Auswahl des Spielmodus. */
	private final JComboBox<GameMode> modusAuswahl = new JComboBox<>(GameMode.values());
	/** Auswahl der Spielfigur. */
	private final JComboBox<Spieler.Art> figurAuswahl = new JComboBox<>(Spieler.Art.values());

	/** Baut die Startseite auf. */
	public StartPanel() {
		super(new BorderLayout(0, 15));
		setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
		setPreferredSize(new Dimension(Board.BREITE, Board.HOEHE));

		JLabel titel = new JLabel("Forest of Secrets", SwingConstants.CENTER);
		titel.setFont(titel.getFont().deriveFont(Font.BOLD, 26f));
		add(titel, BorderLayout.NORTH);

		JTextArea beschreibung = new JTextArea(BESCHREIBUNG);
		beschreibung.setEditable(false);
		beschreibung.setFocusable(false);
		beschreibung.setLineWrap(true);
		beschreibung.setWrapStyleWord(true);
		beschreibung.setOpaque(false);
		beschreibung.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
		add(beschreibung, BorderLayout.CENTER);

		JPanel auswahl = new JPanel(new GridLayout(0, 2, 10, 10));
		auswahl.add(new JLabel("Spielmodus:"));
		auswahl.add(modusAuswahl);
		auswahl.add(new JLabel("Spielfigur:"));
		auswahl.add(figurAuswahl);

		JButton start = new JButton("Start");
		start.addActionListener(_ -> starten());
		JButton exit = new JButton("Exit");
		exit.addActionListener(_ -> SwingUtilities.windowForComponent(this).dispose());
		JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
		buttons.add(start);
		buttons.add(exit);

		JPanel unten = new JPanel(new BorderLayout(0, 15));
		unten.add(auswahl, BorderLayout.CENTER);
		unten.add(buttons, BorderLayout.SOUTH);
		add(unten, BorderLayout.SOUTH);
	}

	/** Startet das Spiel mit der gewählten Figur und dem gewählten Modus. */
	private void starten() {
		GameMode modus = (GameMode) modusAuswahl.getSelectedItem();
		Spieler.Art figur = (Spieler.Art) figurAuswahl.getSelectedItem();
		MainFrame.zeige(this, new GamePanel(new Spieler(figur), modus));
	}
}
