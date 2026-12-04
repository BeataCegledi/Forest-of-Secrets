package fos.model;

/** Das in einem Baum versteckte Schloss. Wer es findet, gewinnt das Spiel. */
public final class Schloss extends Element {

	/** Ob das Schloss schon gefunden wurde. */
	private boolean found;

	/**
	 * Legt das Schloss an.
	 *
	 * @param position Position auf dem Brett
	 */
	public Schloss(Position position) {
		super(position);
	}

	/**
	 * Ob das Schloss schon gefunden wurde.
	 *
	 * @return {@code true}, wenn gefunden
	 */
	public boolean isFound() {
		return found;
	}

	/** Markiert das Schloss als gefunden. */
	public void markFound() {
		found = true;
	}
}
