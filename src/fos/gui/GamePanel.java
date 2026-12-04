package fos.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import fos.draw.Board;
import fos.draw.Symbol;
import fos.logic.Game;
import fos.logic.GameMode;
import fos.logic.MoveResult;
import fos.model.Direction;
import fos.model.Element;
import fos.model.Position;
import fos.model.Schatz;
import fos.model.Spieler;

/** Das Spielfeld: Infozeilen, Board und Steuerung. Die Spiellogik liegt allein in {@link Game}. */
public final class GamePanel extends JPanel {

	/** Versionskennung für die Serialisierung. */
	private static final long serialVersionUID = 1L;

	/** Die Spielfigur. */
	private final transient Spieler spieler;
	/** Der Spielmodus. */
	private final GameMode mode;
	/** Die Spiellogik. */
	private final transient Game game;
	/** Die Zeichenfläche. */
	private final Board board = new Board();
	/** Zeigt die Energie an. */
	private final JLabel infoLabel = new JLabel();
	/** Zeigt die gesuchten Schätze an (PRO-Modus). */
	private final JLabel gesuchtLabel = new JLabel();
	/** Zeigt die Meldung zum letzten Zug an. */
	private final JLabel messageLabel = new JLabel(" ");
	/** Die Pfeil-Buttons zur Steuerung. */
	private final transient List<JButton> pfeilButtons = new ArrayList<>();

	/**
	 * Baut das Spielfeld auf und startet ein neues Spiel.
	 *
	 * @param spieler die Spielfigur
	 * @param mode der Spielmodus
	 */
	public GamePanel(Spieler spieler, GameMode mode) {
		super(new BorderLayout());
		this.spieler = spieler;
		this.mode = mode;
		this.game = new Game(spieler, mode);

		JPanel oben = new JPanel(new GridLayout(0, 1));
		oben.add(infoLabel);
		if (mode == GameMode.PRO) {
			oben.add(gesuchtLabel);
		}
		oben.add(messageLabel);
		add(oben, BorderLayout.NORTH);

		add(board, BorderLayout.CENTER);

		JButton neu = new JButton("Neues Spiel");
		neu.addActionListener(_ -> MainFrame.zeige(this, new StartPanel()));
		JPanel unten = new JPanel(new FlowLayout());
		unten.add(new JLabel("Bewegen mit Buttons oder Pfeiltasten."));
		unten.add(createPfeile());
		unten.add(neu);
		add(unten, BorderLayout.SOUTH);

		for (Direction dir : Direction.values()) {
			KeyBinder.bind(this, dir.name(), () -> moveIfRunning(dir));
		}
		refresh();
	}

	/**
	 * Zieht nur, solange das Spiel läuft.
	 *
	 * @param dir Richtung des Zugs
	 */
	private void moveIfRunning(Direction dir) {
		if (!game.isGameOver()) {
			onMove(dir);
		}
	}

	/**
	 * Baut die Pfeil-Buttons in Kreuzform.
	 *
	 * @return das Panel mit den Buttons
	 */
	private JPanel createPfeile() {
		Direction[][] kreuz = {
				{ null, Direction.UP, null },
				{ Direction.LEFT, null, Direction.RIGHT },
				{ null, Direction.DOWN, null } };
		JPanel pfeile = new JPanel(new GridLayout(3, 3));
		for (Direction[] zeile : kreuz) {
			for (Direction dir : zeile) {
				if (dir == null) {
					pfeile.add(new JLabel());
				} else {
					JButton b = new JButton(dir.symbol());
					b.addActionListener(_ -> onMove(dir));
					pfeilButtons.add(b);
					pfeile.add(b);
				}
			}
		}
		return pfeile;
	}

	/**
	 * Führt einen Zug aus und aktualisiert die Anzeige.
	 *
	 * @param dir Richtung des Zugs
	 */
	private void onMove(Direction dir) {
		MoveResult result = game.move(dir);
		String meldung = result == MoveResult.WRONG_ORDER
				? "Das war leider nicht der nächste gesuchte Schatz, sondern: " + game.getFalscherSchatz().getArt()
				: result.message();
		messageLabel.setText(meldung);
		refresh();
		if (game.isGameOver()) {
			fragNeuesSpiel();
		}
	}

	/** Fragt nach dem Spielende, ob noch einmal gespielt werden soll. */
	private void fragNeuesSpiel() {
		String text = game.isCastleFound()
				? "Herzlichen Glückwunsch! Du hast das Schloss gefunden."
				: "Game Over: Du hast keine Energie mehr.";
		int antwort = JOptionPane.showConfirmDialog(this, text + "\nMöchtest du nochmal spielen?",
				"Spiel beendet", JOptionPane.YES_NO_OPTION);
		if (antwort == JOptionPane.YES_OPTION) {
			MainFrame.zeige(this, new StartPanel());
		} else {
			SwingUtilities.windowForComponent(this).dispose();
		}
	}

	/** Zeichnet Brett, Schatzleiste und Infozeilen neu. */
	private void refresh() {
		board.wipe();
		Schatz falsch = game.getFalscherSchatz();
		for (Element e : game.getElements()) {
			Symbol symbol = (e == falsch) ? Darstellung.symbol(falsch.getArt()) : Darstellung.symbol(e, spieler.getArt());
			place(symbol, e.getPosition());
		}
		place(Darstellung.symbol(spieler.getArt()), spieler.getPosition());

		int x = 5;
		for (Schatz schatz : game.getGefunden()) {
			board.place(Darstellung.symbol(schatz.getArt()), x, Board.LEISTE_Y);
			x += Position.CELL + 5;
		}

		infoLabel.setText("Energie: " + spieler.getEnergy() + " / " + Spieler.MAX_ENERGY);
		if (mode == GameMode.PRO) {
			StringBuilder sb = new StringBuilder("Gesucht: ");
			for (Schatz s : game.getGesucht()) {
				sb.append(s.getArt()).append(", ");
			}
			gesuchtLabel.setText(sb.append("Schloss").toString());
		}

		boolean laeuft = !game.isGameOver();
		for (JButton b : pfeilButtons) {
			b.setEnabled(laeuft);
		}
	}

	/**
	 * Platziert ein Symbol in der Zelle einer Position.
	 *
	 * @param symbol das Symbol
	 * @param pos die Zelle
	 */
	private void place(Symbol symbol, Position pos) {
		board.place(symbol, pos.toPixelX(), pos.toPixelY());
	}
}
