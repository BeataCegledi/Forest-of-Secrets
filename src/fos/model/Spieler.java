package fos.model;

/**
 * Die Spielfigur. Sie startet in der Mitte des Bretts; jeder Schritt kostet
 * Energie, am Rand geht es auf der gegenüberliegenden Seite weiter.
 */
public class Spieler {

	/** Die möglichen Spielfiguren. */
	public enum Art {
		/** Ein Auto, das an Tankstellen auftankt. */
		AUTO,
		/** Ein Hund, der Knochen frisst. */
		HUND
	}

	/** Energie bei vollem Tank. */
	public static final int MAX_ENERGY = 1500;
	/** Energiekosten pro Schritt. */
	private static final int MOVE_COST = 30;
	/** Index der mittleren Zeile bzw. Spalte. */
	private static final int MITTE = Position.SIZE / 2;

	/** Die Spielfigur. */
	private final Art art;
	/** Aktuelle Position, Start ist die Mitte. */
	private Position position = new Position(MITTE, MITTE);
	/** Verbleibende Energie. */
	private int energy = MAX_ENERGY;

	/**
	 * Legt eine Spielfigur an.
	 *
	 * @param art Art der Figur
	 */
	public Spieler(Art art) {
		this.art = art;
	}

	/**
	 * Art der Spielfigur.
	 *
	 * @return die Art
	 */
	public Art getArt() {
		return art;
	}

	/**
	 * Aktuelle Position.
	 *
	 * @return die Position
	 */
	public Position getPosition() {
		return position;
	}

	/**
	 * Verbleibende Energie.
	 *
	 * @return die Energie
	 */
	public int getEnergy() {
		return energy;
	}

	/**
	 * Ob die Energie noch für einen Schritt reicht.
	 *
	 * @return {@code true}, wenn ein Schritt möglich ist
	 */
	public boolean hasEnergy() {
		return energy >= MOVE_COST;
	}

	/**
	 * Geht einen Schritt; am Rand geht es auf der gegenüberliegenden Seite weiter.
	 *
	 * @param dir Richtung des Schritts
	 * @throws IllegalStateException wenn die Energie für einen Schritt nicht reicht
	 */
	public void move(Direction dir) {
		if (!hasEnergy()) {
			throw new IllegalStateException("Nicht genug Energie für einen Schritt.");
		}
		Position ziel = position.plus(dir.delta());
		position = new Position(Math.floorMod(ziel.col(), Position.SIZE), Math.floorMod(ziel.row(), Position.SIZE));
		energy -= MOVE_COST;
	}

	/** Füllt die Energie wieder voll auf. */
	public void refuel() {
		energy = MAX_ENERGY;
	}
}
