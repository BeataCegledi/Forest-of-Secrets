package fos.model;

/**
 * Die Spielfigur. Sie startet in der Mitte des Bretts; jeder Schritt kostet
 * Energie, am Rand geht es auf der gegenüberliegenden Seite weiter.
 */
public class Spieler {

	public enum Art {
		AUTO, HUND
	}

	public static final int MAX_ENERGY = 1500;
	private static final int MOVE_COST = 30;
	private static final int MITTE = Position.SIZE / 2;

	private final Art art;
	private Position position = new Position(MITTE, MITTE);
	private int energy = MAX_ENERGY;

	public Spieler(Art art) {
		this.art = art;
	}

	public Art getArt() {
		return art;
	}

	public Position getPosition() {
		return position;
	}

	public int getEnergy() {
		return energy;
	}

	public boolean hasEnergy() {
		return energy >= MOVE_COST;
	}

	/** @throws IllegalStateException wenn die Energie für einen Schritt nicht reicht */
	public void move(Direction dir) {
		if (!hasEnergy()) {
			throw new IllegalStateException("Nicht genug Energie für einen Schritt.");
		}
		Position ziel = position.plus(dir.delta());
		position = new Position(Math.floorMod(ziel.col(), Position.SIZE), Math.floorMod(ziel.row(), Position.SIZE));
		energy -= MOVE_COST;
	}

	public void refuel() {
		energy = MAX_ENERGY;
	}
}
