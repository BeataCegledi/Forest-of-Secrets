package fos.model;

/** Die vier Bewegungsrichtungen mit ihrer Verschiebung in Rasterzellen. */
public enum Direction {
	UP(0, -1, "↑"), DOWN(0, 1, "↓"), LEFT(-1, 0, "←"), RIGHT(1, 0, "→");

	private final Position delta;
	private final String symbol;

	Direction(int dCol, int dRow, String symbol) {
		this.delta = new Position(dCol, dRow);
		this.symbol = symbol;
	}

	public Position delta() {
		return delta;
	}

	/** Pfeilzeichen für die Beschriftung der Buttons. */
	public String symbol() {
		return symbol;
	}
}
