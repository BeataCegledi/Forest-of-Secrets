package fos.model;

/** Die vier Bewegungsrichtungen mit ihrer Verschiebung in Rasterzellen. */
public enum Direction {
	/** Nach oben. */
	UP(0, -1, "↑"),
	/** Nach unten. */
	DOWN(0, 1, "↓"),
	/** Nach links. */
	LEFT(-1, 0, "←"),
	/** Nach rechts. */
	RIGHT(1, 0, "→");

	/** Verschiebung in Zellen. */
	private final Position delta;
	/** Pfeilzeichen der Richtung. */
	private final String symbol;

	/**
	 * Legt eine Richtung an.
	 *
	 * @param dCol Verschiebung der Spalte
	 * @param dRow Verschiebung der Zeile
	 * @param symbol Pfeilzeichen
	 */
	Direction(int dCol, int dRow, String symbol) {
		this.delta = new Position(dCol, dRow);
		this.symbol = symbol;
	}

	/**
	 * Verschiebung dieser Richtung.
	 *
	 * @return die Verschiebung als Position
	 */
	public Position delta() {
		return delta;
	}

	/**
	 * Pfeilzeichen für die Beschriftung der Buttons.
	 *
	 * @return das Pfeilzeichen
	 */
	public String symbol() {
		return symbol;
	}
}
