package fos.model;

/** Ein in einem Baum versteckter Schatz. */
public final class Schatz extends Element {

	/** Die Arten von Schätzen. */
	public enum Art {
		/** Ein Apfel. */
		APFEL,
		/** Ein Bogen. */
		BOGEN,
		/** Eine Kette. */
		KETTE,
		/** Eine Münze. */
		MUENZE,
		/** Eine Krone. */
		KRONE,
		/** Ein Diamant. */
		DIAMANT,
		/** Ein Herz. */
		HERZ,
		/** Ein Ring. */
		RING,
		/** Ein Schwert. */
		SCHWERT
	}

	/** Die Art des Schatzes. */
	private final Art art;
	/** Ob der Schatz schon gefunden wurde. */
	private boolean found;

	/**
	 * Legt einen Schatz an.
	 *
	 * @param position Position auf dem Brett
	 * @param art Art des Schatzes
	 */
	public Schatz(Position position, Art art) {
		super(position);
		this.art = art;
	}

	/**
	 * Art des Schatzes.
	 *
	 * @return die Art
	 */
	public Art getArt() {
		return art;
	}

	/**
	 * Ob der Schatz schon gefunden wurde.
	 *
	 * @return {@code true}, wenn gefunden
	 */
	public boolean isFound() {
		return found;
	}

	/** Markiert den Schatz als gefunden. */
	public void markFound() {
		found = true;
	}
}
