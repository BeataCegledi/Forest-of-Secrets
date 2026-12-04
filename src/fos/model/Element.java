package fos.model;

/** Gemeinsame Basis aller Dinge, die an einer festen Position auf dem Spielbrett stehen. */
public abstract sealed class Element permits Schatz, Schloss, Power {

	/** Feste Position auf dem Spielbrett. */
	private final Position position;

	/**
	 * Legt ein Element an.
	 *
	 * @param position Position auf dem Brett
	 */
	protected Element(Position position) {
		this.position = position;
	}

	/**
	 * Position des Elements.
	 *
	 * @return die Position
	 */
	public Position getPosition() {
		return position;
	}
}
