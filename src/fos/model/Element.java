package fos.model;

/** Gemeinsame Basis aller Dinge, die an einer festen Position auf dem Spielbrett stehen. */
public abstract sealed class Element permits Schatz, Schloss, Power {

	private final Position position;

	protected Element(Position position) {
		this.position = position;
	}

	public Position getPosition() {
		return position;
	}
}
